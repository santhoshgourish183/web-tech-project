create or replace function public.reject_duplicate_player_name()
returns trigger
language plpgsql
security definer
set search_path = ''
as $function$
declare
    normalized_name text := pg_catalog.lower(pg_catalog.btrim(new.player_name));
begin
    perform pg_catalog.pg_advisory_xact_lock(
        pg_catalog.hashtextextended(normalized_name, 0)
    );

    if exists (
        select 1
        from public.players existing
        where pg_catalog.lower(pg_catalog.btrim(existing.player_name)) = normalized_name
          and existing.id is distinct from new.id
    ) then
        raise exception using
            errcode = '23505',
            message = 'A player with this name is already registered.';
    end if;

    return new;
end;
$function$;

drop trigger if exists reject_duplicate_player_name on public.players;

create trigger reject_duplicate_player_name
before insert or update of player_name on public.players
for each row
execute function public.reject_duplicate_player_name();
