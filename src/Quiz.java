
/*
Durant = A
CP3 = B
Allen Iverson = C
Duncan = D
Question 1: What’s your ideal way to spend a free afternoon
Deep-diving into a hobby for hous - A
Cleaning your room, organizing your calendar, and prepping next week’s strategy - B
Listening to music, dressing up, and going out with friends - C
Finishing chores and then taking a break to play a board game, watch a movie, or read = D
Question 2: How do you react when someone trash talks you?
Plainly state that you’re just better and let your skills do the talking = A
Tattle and hold the grudge forever = B
Immediately fire back with your own trashtalk = C
Stay calm, smile, and outplay them = D
Question 3: You’re in a group project and someone is slacking. What do you do?
Take over and do their part, since you can do it better anyway = A
Organize a group meeting and discuss the importance of accountability = B
You’re the one slacking because you figured you have better things to do = C
Patiently remind them to stay on top of their work = D
Question 4: What is your pregame ritual?
Put on your headphones and warm up without talking to anyone = A
Run through the strategy with your team, making sure everyone knows what they are doing = B
Blast music through your speaker and hype up the team = C
Stretch, hydrate, and repeat the same routine you’ve had forever. Then give a pep talk about teamwork.
Question 5: What is your vibe at parties?
Show up late, hang out on the couch, then leave early without saying goodbye so you can get back to work = A
Help plan and set up the party, constantly make sure things are running smoothly and everyone is having a good time = B
Life of the party, walk in with the best outfit, start conversations, bring the energy = C
Stay late to help the host clean up, say goodbye to everyone and make sure they get home safely = D
Question 6: How would your friends describe you?
Intense, focused, and extremely driven = A
Takes charge as a leader, planning links = B
The best style, the biggest personality, and the funniest stories = C
The voice of reason in the friend group, grounds the group = D
Question 7: How is your room decorated?
Minimal, clean, and focused. You only have what you need = A
Extremely organized and clean = B
Bold, colorful, and expressive = C
Cozy, practical, and simple = D
Question 8: How do you text?
One word responses or reactions = A
Full paragraphs with proper grammar and punctuation = B
Voice notes and emojis = C
You reply 3 hours late because you were busy = D



This is very important, make sure to mix up the order of the answers for each question so that they aren't all the same order

 * Irene Feng Nov 2022
 * This is the class where we create the Quiz and run it. It has the main method.  
 */
import java.util.HashMap;
import java.util.Scanner;

public class Quiz {
        static Scanner sc = new Scanner(System.in);
       
        static HashMap<String, Integer> categoryCount = new HashMap<String, Integer>();

        public static void main(String[] args) throws Exception {
               
                gameIntro();

                while (true) {
                       
                        Category kevin = new Category("Kevin Durant",
                                        "You/’re Kevin Durant, the Slim Reaper, the 7 foot unicorn with the best mid-range in the league. You are focused on your passion 24/7 and don’t care what people think. You will shamelessly switch teams, argue online, and do whatever it takes to win. You don’t rely on flashy celebrations or trashtalk, you just let your skills speak for themselves.");
                        Category chris = new Category("Chris Paul",
                                        "You’re Chris Paul, the Point God and the greatest floor general in basketball history. You love to have control, and you plan things out long in advance. You are petty, like when you got a crucial call by telling a ref that an opponent’s jersey was untucked. You argue every whistle, remember every slight, and out-think everyone on the court.");
                        Category allen = new Category("Allen Iverson",
                                        "You’re Allen Iverson, full of swagger, individuality, and heart. You changed the game with your unique hair and dress. You are bold, expressive, and impossible to ignore. Your game is flashy and unpredictable. You do everything your own way, breaking the mold every time.");
                        Category tim = new Category("Tim Duncan",
                                        "You’re Tim Duncan, the Big Fundamental and the king of doing everything perfectly with zero flash1. You are calm, stable, and never flashy, relying on bank shots, footwork, and good defense. You can put the team on your back and drop the most boring 20 points and 20 rebounds. You are like the dad of the team.");
                        // Create Questions
                        Question q1 = new Question("What is your ideal way of spending an afternoon?");
                // Attach Answers to Questions
                q1.possibleAnswers[3] = new Answer("Deep-diving into a hobby for hours", kevin);
                q1.possibleAnswers[1] = new Answer(
                                "Cleaning your room, organizing your calendar, and prepping next week’s schedule",
                                chris);
                q1.possibleAnswers[0] = new Answer("Listening to music, dressing up, and going out with friends",
                                allen);
                q1.possibleAnswers[2] = new Answer(
                                "Relaxing with an activity like watching a movie, playing a game, or reading", tim);

                Question q2 = new Question("How do you react when someone trash talks you?");
                q2.possibleAnswers[0] = new Answer("Fire back with your own trash talk", allen);
                q2.possibleAnswers[2] = new Answer("Stay calm and smile, then outplay them", tim);
                q2.possibleAnswers[3] = new Answer("Ignore them and let your skills do the talking", kevin);
                q2.possibleAnswers[1] = new Answer("Tattle to the ref and hold the grudge forever", chris);

                Question q3 = new Question("You're in a group project, and someone is slacking. What do you do?");
                q3.possibleAnswers[0] = new Answer("Patiently remind them to stay on top of their work", tim);
                q3.possibleAnswers[2] = new Answer(
                                "Organize a group meeting and discuss the importance of accountability", chris);
                q3.possibleAnswers[3] = new Answer("Take over and do their part, since you can do it better anyway",
                                kevin);
                q3.possibleAnswers[1] = new Answer("You're the one slacking because you have better things to do",
                                allen);
                Question q4 = new Question("What is your pregame ritual?");
                q4.possibleAnswers[1] = new Answer("Blast music through your speaker and hype up the team", allen);
                q4.possibleAnswers[3] = new Answer(
                                "Stretch, hydrate, and repeat the same routine you’ve had forever. Then give a pep talk about teamwork.",
                                tim);
                q4.possibleAnswers[2] = new Answer(
                                "Run through the strategy with your team, making sure everyone knows what they are doing",
                                chris);
                q4.possibleAnswers[0] = new Answer("Put on your headphones and warm up without talking to anyone",
                                kevin);
                Question q5 = new Question("What is your vibe at parties?");
                q5.possibleAnswers[1] = new Answer(
                                "Life of the party, walk in with the best outfit, start conversations, bring the energy",
                                allen);
                q5.possibleAnswers[0] = new Answer(
                                "Stay late to help the host clean up, say goodbye to everyone and make sure they get home safely",
                                tim);
                q5.possibleAnswers[3] = new Answer(
                                "Help plan and set up the party, constantly make sure things are running smoothly and everyone is having a good time",
                                chris);
                q5.possibleAnswers[2] = new Answer(
                                "Show up late, hang out on the couch, then leave early so you can get back to work",
                                kevin);
                Question q6 = new Question("How would your friends describe you?");
                q6.possibleAnswers[3] = new Answer("The best style, the biggest personality, and the funniest stories",
                                allen);
                q6.possibleAnswers[1] = new Answer("The voice of reason in the friend group, grounds the group", tim);
                q6.possibleAnswers[0] = new Answer("Takes charge as a leader, planning links", chris);
                q6.possibleAnswers[2] = new Answer("Intense, focused, and extremely driven", kevin);
                Question q7 = new Question("How is your room decorated?");
                q7.possibleAnswers[2] = new Answer("Bold, colorful, and expressive", allen);
                q7.possibleAnswers[1] = new Answer("Cozy, practical, and simple", tim);
                q7.possibleAnswers[3] = new Answer("Extremely organized and clean", chris);
                q7.possibleAnswers[0] = new Answer("Minimal, clean, and focused. You only have what you need", kevin);
                Question q8 = new Question("How do you text?");
                q8.possibleAnswers[3] = new Answer("Voice notes and emojis", allen);
                q8.possibleAnswers[0] = new Answer("You reply 3 hours late because you were busy", tim);
                q8.possibleAnswers[2] = new Answer("Full paragraphs with proper grammar and punctuation", chris);
                q8.possibleAnswers[1] = new Answer("One word responses or reactions", kevin);
                Question q9 = new Question("What is your favorite type of movie?");
                q9.possibleAnswers[0] = new Answer("Action-packed blockbusters with intense fight scenes", kevin);
                q9.possibleAnswers[2] = new Answer("Thought-provoking dramas that explore complex characters", tim);
                q9.possibleAnswers[1] = new Answer("Comedies that keep you laughing from start to finish", allen);
                q9.possibleAnswers[3] = new Answer("Documentaries that provide in-depth information on various topics",
                                chris);

               

                Question[] qList = { q1, q2, q3, q4, q5, q6, q7, q8 };
                for (Question q : qList) {
                        Category c = q.ask(sc);
                        c.points++;
                }
              
                Category[] cList = { kevin, chris, allen, tim };
               
                int index = getMostPopularCatIndex(cList);
                System.out.println("If you were an NBA player, you would be " + cList[index].label + ". ");

                System.out.println(cList[index].description);
                categoryCount.put(cList[index].label, categoryCount.getOrDefault(cList[index].label, 0) + 1);
                for (String key : categoryCount.keySet()) {
                      System.out.println(key + ", " + categoryCount.get(key));
                }

                // Ask whether to play again
                System.out.println("Enter '1' to play again, or any other key to quit.");
                String again = sc.next();
                if (!again.equals("1")) {
                        System.out.println("Thanks for playing!");
                        break;
                }
               
        }
        }

        public static void gameIntro() {
              
                System.out.println("Which NBA Player Are You?");
                System.out.println("You get to choose numbers 1-4 for every question. Enter '1' to play!");
                int play = sc.nextInt();
                if (play != 1) {
                        System.out.println("Unidentifiable input. Please enter '1' to play");
                        gameIntro();
                }
        }

        public static int getMostPopularCatIndex(Category[] counts) {
                int maxCount = 0;
                int maxIndex = 0;
                for (int i = 0; i < counts.length; i++) {
                        if (counts[i].points > maxCount) {
                                maxCount = counts[i].points;
                                maxIndex = i;
                        }
                }
                return maxIndex;
        }
}
