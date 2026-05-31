package bg.fmi.esports;
import java.util.*;
public class Tournament {
  public final String title; public final String game; public final int maxTeams; public String status;
  public final Set<String> teams = new HashSet<>();
  public Tournament(String title, String game, int maxTeams, String status){this.title=title;this.game=game;this.maxTeams=maxTeams;this.status=status;}
}
