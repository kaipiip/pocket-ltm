# Pocket LTM
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)  
[![codecov](https://codecov.io/gh/kaipiip/pocket-ltm/graph/badge.svg?token=LHSX1STJP0)](https://codecov.io/gh/kaipiip/pocket-ltm) (Does not yet include tests for packages data/ and ui/ (composable and instrumentation tests))  
[![Android CI](https://github.com/kaipiip/pocket-ltm/actions/workflows/android.yml/badge.svg)](https://github.com/kaipiip/pocket-ltm/actions/workflows/android.yml)
#### Pocket long-time-memory Android app
The application is a simple tool I designed for personal use to help creating a shopping list 
for groceries or other things to acquire. The app works as a personal 
"long-time-memory unit in my pocket" by extending basic shopping list's functionalities
with a possibility to create and save recipes. This will ease the burden of figuring out
what to eat and buy, as I struggle to remember different foods exist and what ingredients
they contain.
The program will also support creating and saving custom lists for other 
personal needs in the future.  
Application development started as a desktop app with Java and JavaFX for the Programming 2 
-course in spring 2026 at the University of Jyväskylä as my 
[excercise assigment](https://github.com/kaipiip/ListsApp). The idea for this application came 
from my personal needs, and I'll continue developing the app mobile compatible with Android Studio 
and Kotlin during my free time.

## App Features and current development progression &#x2610;/&#x2611;
### Main view:
#### As a user:
1. &#x2611; I can view today's shopping list 
2. &#x2611; I can list items to the shopping list 
3. &#x2611; I can check items off of the shopping list 
4. &#x2611; I can remove items from the shopping list
5. &#x2611; I can empty the shopping list
6. &#x2611; I can close the app and re-open it with same items on the shopping list as there were before closing it
7. &#x2610; I can navigate between different views and the app remembers my shopping list
8. &#x2611; The app's color scheme adapts to my preferred OS theme (light/dark)
9. &#x2610; I can navigate to create and save a new recipe's ingredient list
10. &#x2610; I can navigate to view saved recipes
11. &#x2610; I can save current shopping list as a personal list
12. &#x2610; I can navigate to view my saved lists
13. &#x2611; I am notified of invalid input and cannot add empty lines to shopping list 
14. &#x2611; Whitespace from my input is trimmed

### New recipe view
#### As a user:
1. &#x2610; I can name a new recipe
2. &#x2610; I can choose a category for this recipe
3. &#x2610; I can add ingredients to the recipe with amount and unit of measure
4. &#x2610; I can see ingredients that I have already listed to this recipe
5. &#x2610; I can remove any already listed ingredient
6. &#x2610; I can save this recipe
7. &#x2610; I can add the saved recipe's ingredients to today's shopping list
8. &#x2610; I can navigate back to main view
9. &#x2610; I am notified of invalid and missing input and cannot add empty lines to recipe
10. &#x2610; Whitespace from my input is trimmed

### Recipe view
#### As a user:
1. &#x2610; I can view my saved recipes
2. &#x2610; I can choose any of the recipes to add its ingredients to today's shopping list
3. &#x2610; I can choose any ingredient from any recipe to add it to the shopping list
4. &#x2610; if I add multiple times the same ingredient from different recipes to the shopping list,
the ingredient appears only once on the shopping list with summed amount.
5. &#x2610; I can remove any recipe
6. &#x2610; I can navigate to create and save a new recipe's ingredient list
7. &#x2610; I can navigate back to main view
8. &#x2610; I can edit all information of any recipe
9. &#x2610; I can sort the recipes by their category or alphabetically
10. &#x2610; I can search for any recipe with text input, and it will be highlighted in the view

### Lists view
#### As a user:
1. &#x2610; I can view my saved personal lists
2. &#x2610; I can choose any of the lists to add its contents to today's shopping list
3. &#x2610; I can choose any item from any list to add to the shopping list
4. &#x2610; I can remove any saved list
5. &#x2610; I can edit the content's and title of any list
6. &#x2610; I can check off items from any list to mark them as completed/acquired
7. &#x2610; I can navigate back to main view
