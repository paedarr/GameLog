# Code Walkthrough

Refer to <GameFetcher.md> for what the config in detail looks like to setup the enviornment

---
1.

The Client ID, and Client Secret, which are used to access game information via IGDB, are pulled from the Twitch Dev Project Interface. This looks like the following:

![Twitch dev interface](walkthrough_resources/twitchdev_igdb_page_ex.png)


---

### Starting Spring Boot

2. 


Running the following:

`GameLog % ./mvnw spring-boot:run`

Gives us:
```
[INFO] 
[INFO] -------------------------< com.<user>:backend >-------------------------
[INFO] Building gamelog 0.0.1-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] >>> spring-boot:4.1.1:run (default-cli) > test-compile @ backend >>>
[INFO] 
[INFO] --- resources:3.5.0:resources (default-resources) @ backend ---
[INFO] Copying 1 resource from src/main/resources to target/classes
[INFO] Copying 0 resource from src/main/resources to target/classes
[INFO] 
[INFO] --- compiler:3.15.0:compile (default-compile) @ backend ---
[INFO] Recompiling the module because of added or removed source files.
[INFO] Compiling 8 source files with javac [debug parameters release 25] to target/classes
[INFO] 
[INFO] --- resources:3.5.0:testResources (default-testResources) @ backend ---
[INFO] skip non existing resourceDirectory ~/GameLog/backend/src/test/resources
[INFO] 
[INFO] --- compiler:3.15.0:testCompile (default-testCompile) @ backend ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 1 source file with javac [debug parameters release 25] to target/test-classes
[INFO] 
[INFO] <<< spring-boot:4.1.1:run (default-cli) < test-compile @ backend <<<
[INFO] 
[INFO] 
[INFO] --- spring-boot:4.1.1:run (default-cli) @ backend ---
[INFO] Attaching agents: []

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot ::                (v4.1.1)

```

The Spring Boot backend infrastructure is now active, so we can move on to the next step.

---

### Starting up React

3. 

This is the easiest part, as it just requires being in the main directory, and running `npm run dev`.

---

### The Interface

4. 

The interface is still very much a work in progress, but here's what it looks like:

![GameLog Main Page](walkthrough_resources/mainpage_sc.png)

The new games section was a pretty difficult thing to get working, mostly because IGDB uses it's own JSON-esk object structure, and fetching the most recent games, across all consoles, was slightly difficult to get working without duplicates.

> A lot of the page is still unfinished, that's why there are placeholder text items like `[SEARCH BAR HERE]` and `[NOTIFICATIONS ICON]`. Yes it's pretty ugly, but the styling will come last.


Let's click on a game. I'm going to click on the entry for Grand Theft Auto VI:

![Page click example](walkthrough_resources/game_click_ex.png)

You can see we have a brand new image, not the same as the thumbnail image. This entire page is being created dynamically, via the `GamePage.jsx` React file. It is fetching everything, per Spring Boot, from IGDB and placing it dynamically on our page.

---

### Login Functionality (broken)

5. 

The main functionality of this site is dependant on user reviews, and thus, users. To read more about its current state, scroll below the image.

![User login example](walkthrough_resources/login_ex.png)

It isn't much right now, but this is the basic structure of the login page. 

#### Current State

MongoDB issues

![MongoDB interface](walkthrough_resources/mongodb_interface_ex.png)

> Currently, the login functionality does not work. At this moment, the connection with `Mongo DB` is not working; and this is something I've been troubleshooting for a bit. It's currently a bug I'm actively tracking, but my main suspicion involves the logic in Spring Boot that is causing MongoDB not to work.