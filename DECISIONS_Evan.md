# LiveLegends — Decisions Lab

**Project:** Fans guess who will win gaming competitions. They earn points when they guess correctly.

**Data:** streamer name, email, game, entry fee, viewers, prediction, and result.

## The 10 decisions

1. **Simple if:** Checks if anyone is watching.
2. **If/else:** Checks if the entry is free or paid.
3. **Else-if:** Checks which game is being played. Four possible answers.
4. **Else-if:** Sorts the fee into free, cheap, or expensive.
5. **Else-if:** Sorts the audience into small, medium, or large.
6. **Nested if:** Checks that an email exists and has an `@`.
7. **Compound `&&`:** Checks if the prediction matches the result. It also uses short-circuiting: if the prediction is `null`, Java skips the next check.
8. **Compound `||` and `!`:** A fan gets a bonus if the event is featured OR the entry is not paid.
9. **De Morgan's Law:** Checks that `!(A && B)` and `!A || !B` give the same answer.
10. **Choice:** Uses `switch` to choose the event page.

Game names and predictions are compared using `.equals()`, not `==`.

## Test results

The actual results below are the results printed by the test cases in `Decisions.java`.

| Decision | Input | Expected result | Actual result |
|---|---|---|---|
| 1 | 500 viewers | true | true |
| 1 | 0 viewers | false | false |
| 2 | fee = 0 | Free | Free |
| 2 | fee = 5 | Paid | Paid |
| 3 | Fortnite | Fortnite | Fortnite |
| 3 | Minecraft | Minecraft | Minecraft |
| 3 | Valorant | Valorant | Valorant |
| 3 | Chess | Other | Other |
| 4 | fee = 0 | Free | Free |
| 4 | fee = 5 | Cheap | Cheap |
| 4 | fee = 20 | Expensive | Expensive |
| 5 | 500 viewers | Small | Small |
| 5 | 5,000 viewers | Medium | Medium |
| 5 | 20,000 viewers | Large | Large |
| 6 | fan@email.com | Valid | Valid |
| 6 | fanemail.com | Invalid | Invalid |
| 6 | null email | Invalid | Invalid |
| 7 | Alex predicts Alex | true | true |
| 7 | Alex predicts Sam | false | false |
| 7 | null prediction | false, no error | false, no error |
| 8 | featured=true, paid=true | true | true |
| 8 | featured=false, paid=false | true | true |
| 8 | featured=false, paid=true | false | false |
| 9 | A=true, B=true | false; expressions match | false; match |
| 9 | A=true, B=false | true; expressions match | true; match |
| 9 | A=false, B=true | true; expressions match | true; match |
| 9 | A=false, B=false | true; expressions match | true; match |
| 10 | Fortnite | Fortnite Page | Fortnite Page |
| 10 | Minecraft | Minecraft Page | Minecraft Page |
| 10 | Valorant | Valorant Page | Valorant Page |
| 10 | Chess | Main Page | Main Page |
| 10 | null | Main Page | Main Page |

## Point calculation tests

| Input | Expected | Actual |
|---|---:|---:|
| Points: 10, 0, 10, 5 | 25 | 25 |
| 3 correct out of 4 | 75% | 75% |
| 0 correct out of 0 | 0% | 0% |

## AI use log

I used **OpenAI ChatGPT (GPT-6), December 24, 2026**, to help write and simplify the Java code and test descriptions. I reviewed the code and am responsible for understanding and explaining it.
