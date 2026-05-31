package bg.fmi.esports;
import java.util.*;
public class EsportsService {
  private final Map<String, User> users = new HashMap<>();
  private final Map<String, Team> teams = new HashMap<>();
  private final Map<String, Tournament> tournaments = new HashMap<>();
  private final Map<String, Match> matches = new HashMap<>();
  public void seed(){ users.clear(); teams.clear(); tournaments.clear(); matches.clear();
    users.put("player@fmi.bg", new User("Ivan","player@fmi.bg","secret123",Role.PLAYER));
    users.put("org@fmi.bg", new User("Org","org@fmi.bg","secret123",Role.ORGANIZER));
    teams.put("FMI Wolves", new Team("FMI Wolves","player@fmi.bg"));
    Tournament t = new Tournament("Spring Cup","Dota 2",2,"open"); tournaments.put(t.title,t);
    Match m = new Match("M1","finished"); matches.put(m.id,m);
  }
  public String register(String name,String email,String password,String roleText){
    if(name==null||name.isBlank()) return "Името е задължително";
    if(email==null||!email.contains("@")) return "Невалиден имейл";
    if(password==null||password.length()<6) return "Паролата е твърде кратка";
    Role role; try{ role=Role.valueOf(roleText.toUpperCase()); }catch(Exception e){ return "Невалидна роля"; }
    if(users.containsKey(email)) return "Имейлът вече е регистриран";
    users.put(email,new User(name,email,password,role)); return "Регистрацията е успешна";
  }
  public String enroll(String email,String teamName,String tournamentTitle){
    User u=users.get(email); if(u==null) return "Потребителят не е влязъл";
    if(u.role()!=Role.PLAYER) return "Само играч може да записва отбор";
    Team team=teams.get(teamName); if(team==null) return "Отборът не съществува";
    Tournament t=tournaments.get(tournamentTitle); if(t==null) return "Турнирът не съществува";
    if(!"open".equals(t.status)) return "Турнирът не е отворен за записване";
    if(t.teams.contains(teamName)) return "Отборът вече е записан";
    if(t.teams.size()>=t.maxTeams) return "Няма свободни места";
    t.teams.add(teamName); return "Отборът е записан успешно";
  }
  public String createTournament(String email, String tournamentName) {
    User user = users.get(email);

    if (user == null) {
      return "Потребителят не е влязъл";
    }

    if (user.role() != Role.ORGANIZER) {
      return "Нямате права за създаване на турнир";
    }

    if (tournamentName == null || tournamentName.isBlank()) {
      return "Името на турнира е задължително";
    }

    if (tournaments.containsKey(tournamentName)) {
      return "Турнирът вече съществува";
    }

    Tournament tournament = new Tournament(tournamentName, "Dota 2", 8, "open");
    tournaments.put(tournamentName, tournament);

    return "Турнирът е създаден успешно";
  }
  public void fillTournament(String title){ Tournament t=tournaments.get(title); if(t!=null){ t.teams.add("Team A"); t.teams.add("Team B"); } }
  public void closeTournament(String title){ Tournament t=tournaments.get(title); if(t!=null) t.status="closed"; }
  public String confirmResult(String email,String matchId,String winner){
    User u=users.get(email); if(u==null) return "Потребителят не е влязъл";
    if(u.role()!=Role.ORGANIZER && u.role()!=Role.ADMIN) return "Нямате права за потвърждаване на резултат";
    Match m=matches.get(matchId); if(m==null) return "Мачът не съществува";
    if(!"finished".equals(m.status)) return "Мачът още не е завършен";
    if(winner==null||winner.isBlank()) return "Победителят е задължителен";
    if(m.winner!=null) return "Резултатът вече е потвърден";
    m.winner=winner; return "Резултатът е потвърден";
  }
  public void addMatch(String id,String status){ matches.put(id,new Match(id,status)); }
}
