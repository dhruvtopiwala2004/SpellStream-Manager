# Journal

## Phase 1

In this phase, I created a Spell class and used an ArrayList to store 10 different spells. I learned that a class is a blueprint, while objects are individual instances with their own values. I also used a loop to print all the spells.

## Phase 2

I used the filter operation to select spells from a specific school. The lambda expression checks each spell and keeps it if the school matches. The collect operation stores the matching spells in a new list.

## Phase 3

I used sorted to arrange spells from highest to lowest power level. Intermediate operations like filter and sorted are lazy because they wait for a terminal operation. The collect operation executes the pipeline and creates the resulting list.

## Phase 4

My stream pipeline starts with the ArrayList of spells. I use filter to select the school, sorted to rank the spells, map to extract their names, and limit to keep the top three. Finally, collect stores the results in a new list.

## Phase 5

I tested the program with an unavailable school, spells with equal power levels, and a different school of magic. AI suggested testing empty results and duplicate power levels. These tests helped me understand how streams handle different situations.