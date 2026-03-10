# My Personal Project

## TASK 1

A closet tracking application where you could organize your closet in several different ways. 
Your closet can be organized by 
- color
- season
- material
- type of clothing 
- whether it is a favorite 
Other features are
- adding items
- deleting items
- viewing the entire closet
- partially viewing the closet
There will also be a Wishlist section on the application where the customer can store items that they want to purchase in the future. 

## TASK 2

Proposal

This application can be used by the public and it will be accessible and relevant to everyone. However, it will mainly be targeted to girls and women. It’s a way of them being able to organize their closet, making their clothes more accessible for them, allowing them to easily create outfits for school, work, or even social events wherever they are.  

I’ve always struggled with planning my outfits without ransacking my closet daily. Many people forget what they own if it's hidden in their closet. My application will allow people to fully optimize their closet and be conscious of what’s being worn and what’s not being worn. This makes it easier for them to downsize their clothing when necessary and knowing what should and shouldn’t be donated.  

 


## User Stories

As a user, I want to be able to add a new item to my closet.

As a user, I want to be able to delete an item from my closet.

As a user, I want to organize and see my closet by color.

As a user, I want to be able to organize and see my closet by the season.

As a user, I want to only see the favorite items in my closet.

As a user, I want to be able to organize and see my closet by clothing type.

As a user, I want to see a viewing list of all the clothes in my closet.

Aa a user, I want to be able to save my closet to file.

As a user, I want to be able to view my closet from file.

## Instructions for End User

You can generate the first required action related to the user story "adding a new item to the closet" by clicking on either the button in the home tab called Add Item where it would take you to the Add Item tab or you can directly click on the add item tab.
Within the tab, you enter all the details related to the item, and the you press "Add Item".

You can generate the second required action related to the user story "removing an item to the closet" by either clicking on the remove item button in the home tab or directly clicking on the remove item tab located in the bottom tabbed pane. 
Within the tab, you have to enter the name of the item, and then press "Remove Item".

You can locate my visual component by noticing when my application opens, a splash screen opens up with a progress bar.

You can save the state of your closet by pressing the "Save Closet" Button within the Home Tab Panel

You can reload the state of your closet by pressing the "Load Closet" Button within the the Opening Frame.

You can create a new closet by pressing the "New Closet" Button within the Opening Panel.

## Phase 4: Task 2
EVENT LOG: 
Tue Nov 26 23:36:29 PST 2024
The Entire Closet is taken
Tue Nov 26 23:36:29 PST 2024
The Entire Closet is taken
Tue Nov 26 23:36:36 PST 2024
The Entire Closet is taken
Tue Nov 26 23:36:36 PST 2024
Added Item to the closet
Tue Nov 26 23:36:37 PST 2024
The Entire Closet is taken

## Phase 4: Task 3

When making my UML, I realized that I had alot of private fields for the same closet instance and the same ViewClosetPanel instance. I wish I created a private abstract class that would extend JTabbedPane and have all of my tabs extend it. I saw it done in the home system example that I used for reference, however, I just didn't have enough time to implement it. Due to the lack of the class, my code became a bit messy and it was hard to keep track of everything and I also had to ensure that all of those classes were referring to the same clsoet instance.

Another thing that I wish I could refactor was my tabs referencing my viewClosetPanel repeatedly. I wish I created either a field within my ViewClosetPanel or a completely seperate class that my tabs would extend rather than taking the viewClosetPanel instance as parameters in their constructors.
