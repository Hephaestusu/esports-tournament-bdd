package bg.fmi.esports.steps;

import bg.fmi.esports.EsportsService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EsportsSteps {
    private final EsportsService service = new EsportsService();
    private String actualMessage;

    @Given("системата е стартирана с начални данни")
    public void systemStarted() { service.seed(); }

    @When("потребител се регистрира с име {string}, имейл {string}, парола {string} и роля {string}")
    public void registerUser(String name, String email, String password, String role) {
        actualMessage = service.register(name, email, password, role);
    }

    @When("потребител {string} записва отбор {string} за турнир {string}")
    public void enrollTeam(String email, String team, String tournament) {
        actualMessage = service.enroll(email, team, tournament);
    }

    @Given("турнир {string} е запълнен")
    public void tournamentIsFull(String tournament) { service.fillTournament(tournament); }

    @Given("турнир {string} е затворен")
    public void tournamentIsClosed(String tournament) { service.closeTournament(tournament); }

    @When("потребител {string} потвърждава резултат за мач {string} с победител {string}")
    public void confirmResult(String email, String matchId, String winner) {
        actualMessage = service.confirmResult(email, matchId, winner);
    }

    @Given("съществува мач {string} със статус {string}")
    public void matchExists(String matchId, String status) { service.addMatch(matchId, status); }

    @Then("системата показва съобщение {string}")
    public void assertMessage(String expected) { assertEquals(expected, actualMessage); }

    @When("организатор {string} създава турнир {string}")
    public void organizerCreatesTournament(String email, String tournament) {
        actualMessage = service.createTournament(email, tournament);
    }

    @When("потребител {string} създава турнир {string}")
    public void userCreatesTournament(String email, String tournament) {
        actualMessage = service.createTournament(email, tournament);
    }
}
