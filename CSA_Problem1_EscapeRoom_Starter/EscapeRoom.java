/*
- Problem 1: Escape Room
- 
- V1.0
- 10/10/2019
- Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
- Create an escape room game where the player must navigate
- to the other side of the screen in the fewest steps, while
- avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {
      /* TODO: get all the commands working */
      /* Your code here */
      // reset move distance each turn and read the player's command
      px = 0;
      py = 0;
      System.out.println("Please enter '?' if you need help");
      String action = UserInput.getLine();
      
      // set x or y step size for single-space directional moves
      if (action.equals("right") || action.equals("r")) {
        px = m;
      }
      else if (action.equals("left") || action.equals("l")) {
        px = -m;
      }
      else if (action.equals("up") || action.equals("u")) {
        py = -m;
      }
      else if (action.equals("down") || action.equals("d")) {
        py = m;
      }
      // added: jump over 1 space (2x step size) in the chosen direction
      else if (action.equals("jump") || action.equals("jr")) {
        px = m * 2;
      }
      else if (action.equals("jumpleft") || action.equals("jl")) {
        px = -(m * 2);
      }
      else if (action.equals("jumpup") || action.equals("ju")) {
        py = -(m * 2);
      }
      else if (action.equals("jumpdown") || action.equals("jd")) {
        py = m * 2;
      }
      // added: pick up a prize on the current space and update score
      else if (action.equals("pickup") || action.equals("p")) {
        score += game.pickupPrize();
        System.out.println("score=" + score);
      }
      // added: check for a trap on the current space before springing it (or apply penalty)
      else if (action.equals("spring") || action.equals("s")) {
        if (game.isTrap(0, 0)) {
          score += game.springTrap(0, 0);
        }
        else {
          System.out.println("No trap here! -5 points.");
          score -= 5;
        }
        System.out.println("score=" + score);
      }
      // added: reset the board to replay and update score
      else if (action.equals("replay") || action.equals("r")) {
        score += game.replay();
        System.out.println("score=" + score);
        System.out.println("steps=" + game.getSteps());
        System.out.println("Restarting the game!");
      }
      // show all available commands (updated to include spring)
      else if (action.equals("help") || action.equals("?")) {
        System.out.println("Valid commands: right (r), left (l), up (u), down (d),");
        System.out.println("jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd),");
        System.out.println("pickup (p), spring (s), replay (r), quit (q), help (?)");
      }
      // exit the game loop when the player quits
      else if (action.equals("quit") || action.equals("q")) {
        System.out.println("Thanks for playing! Your final score is " + score);
        play = false;
      }
      // deduct 5 points if the user types an unrecognized command
      else {
        System.out.println("Invalid command! -5 points.");
        score -= 5;
        System.out.println("score=" + score);
      }

      // move the player if a direction was chosen and update the running score
      if (px != 0 || py != 0) {
        score += game.movePlayer(px, py);
        System.out.println("score=" + score);
        System.out.println("steps=" + game.getSteps());
      }
    }
  }
}
