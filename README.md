> *this readme file is still under construction*

# Direct Index Sorting Algorithm

The Direct Index Sorting algorithm works by looking at the number at the first index, and than it will loop over the entire array. For every time we see that our first index number, is larger than the next number, we increase a counter.

The counter determines the index at which we place the number. Making it so this number only has to be sorted once.

## Contents

- [Why did i make this?](#why-did-i-make-this)
- [How it works](#how-it-works)
- [Problems i faced](#problems-i-faced)
    - [The looping problem](#the-looping-problem)
    - [Swapping to the wrong spot](#swapping-to-the-wrong-spot)
    - [Duplicates where do i put you](#duplicates-where-do-i-put-you)
    - [The last change](#the-last-change)



# Why Did I Make This

While learning about Data Structures and Algorithms (DSA), i wondered what it would be like to create my own sorting algorithm.
This sparked my imagination, to create an algorithm that takes the first number, and instantly places it at the correct spot.  
With this idea in mind, i started the challenge of making it.

# How It Works

Lets say we have an array of the values: `int[] values = {20, 8, 14, 5}`.
What we do is we look at the first value, right now thats 20. And we look at the number after that, which is 8 in this case. We than ask, is 20 higher than 8? `if(values[index] > values[j])`


If yes, we increase our counter by 1. `counter += 1`
And that means we will have to swap numbers: `mustSwap = true;`
Before we go and swap any numbers however, we will keep looping over the array, and keep asking the question, is 20 higher than what ever number comes next?

At the end of the loop, our counter will be at 3. Because 20 is higher than all 3 other numbers in the array.

**Why is this counter important?**  
For this we have to look at how the indexes in an array work. The first value, number 20. Starts at index 0, after that we have index 1, this is where number 8 is located.
Than we get index 2 which is 14, and index 3, which is 5.
(remember the index = location of the number)  
<img src="pictures/Array_1.png" width="500">


**Swapping the values**  
We go on to check if our boolean `if(mustSwap == true)` is set to "true".
Because we have a counter of 3, and our boolean has been set to "true", we will now swap 20, to the correct index. We do that as follows.  
``` 
temp = values[counter];
values[counter] = values[index];
values[index] = temp;
```

- First we will fill "temp" variable with the value where 20 is going to be swapped to: `temp = values[counter]`. This means that "temp" will now hold the value of 5. That is the last number in our array, and is located at? You guessed in: index 3.
- Next we will override the value of 5, with the value of 20. `values[counter] = values[index]` (remember here that `values[index]`, the variable index here still holds the value of 0. As explained earlier 0 was the first spot of our array. And counter hold the value of 3)
- Lastly we place the number 5 at the start of the array: `values[index] = temp`.
You can now see the values have swapped:  
<img src="pictures/Array_2.png" width="500">

After this we need to reset out counter & mustSwap variables: `counter = index;` and `mustSwap = false;`

Then we will start at the beginning again. And we will look or the number 5 is higher then any of the other numbers. Since number 5 is not higher than any of the other numbers. we increment our index: `index += 1` and our counter aswell `counter = index`.
This causes us to start from the second position (index 1), and we will keep looping untill all numbers are sorted.  
<img src="pictures/Array_3.png" width="500">


# Problems I Faced


### The Looping Problem
The first problem i faced had to do with the looping. What i learned from other Array sorting algorithms was that they usually take 2 for loops, and nest them. This however would cause after 1 pass of the inner loop, that the outer loop would also increment. This is a problem because we cannot be sure yet that the value at index 0 is sorted yet.

``` 
for (int i = 0; i < n; i++) { 
    for (int j = i + 1; j < n; j++) {
        if(values[i] > values[j]) {
            counter += 1;
            mustSwap = true;
        }
    }
    if(mustSwap == true) {
        temp = values[counter];
        values[counter] = values[i];
        values[i] = temp;

        counter = i;
        mustSwap = false;
    }
    else {
        i -= 1;
    }
}
```

To fix this problem i decided to use a do-while loop, in combination with a boolean. I would keep looping as long as `swapped == true`. This would ofcourse be a problem in itself. Just take a look at the following code:

```
    do {
        for (int j = i + 1; j < n; j++) {
            if(values[i] > values[j]) {
                counter += 1;
            }
        }
        if(counter > 0) {
            temp = values[counter];
            values[counter] = values[i];
            values[i] = temp;
            
            swapped = true;
            counter = 0;
        }
        else {
            swapped = false;
        }
    }
    while(swapped == true);
```
The problem here is that, the moment the first number in the array no longer needs to be swapped. We set our boolean to false `swapped = false;`. Great right? Well no... This also means we stop looping all together, and are not looking at the rest of the array, and thus they shall not be sorted.

oke, so we need to keep looping. And we need to do that untill the ENTIRE array is sorted. So maybe we can change the boolean value, and keep looping as long as the array is **not** sorted: `while(arrayIsSorted == false)`.

**How do we know when the array is sorted?**  
I answered this question by asking, have we looked over every single one of our values, and, if they are larger than the ones after it? If we have looked over all values, thats when we can stop looping.
``` 
    if(index == n) {
        arrayIsSorted = true;
    }
```
Here index stands for the index (the left number in the array), where a value resides, that we check against the other values (the right side of the array)
If this index reaches the end of the array, we have looked over all values.


This is a great start. However we can make some more changes.
For starters, we are no longer going to check or the counter is larger than 0 `counter > 0`. Instead we keep track of a boolean value, that will tell us if we need to swap numbers or not.

``` 
if(mustSwap == true) {
    temp = values[counter];
    values[counter] = values[index];
    values[index] = temp;

    counter = index;
    mustSwap = false;
}
else {
    index += 1;
    counter = index;
}
```
**What happens if we do not swap?**  
Well that means we are done with the value in the first position (index 0). Now we can increase our index: `index += 1`, and we have the counter follow the index: `counter = index;`. We will now start looping again, but from the second position (index 1).

### Swapping To The Wrong Spot
You might have noticed in the code above, that we have the counter following what ever the index is. `counter = index`. Why do we do this?

Imagine you have to swap a value that is on index 3, you make your loop. And your counter says 1. That means the value on index 3, is higher than execatly 1 number, that comes **after** it. But how does our swapping logic works? `values[counter] = values[index]`.
This causes the value at index 1 to swap with a value that comes after it, the value at index 3! Now hold on, thats the wrong spot!  
Why this is happening? Because in previous code we always set counter back to 0.

To fix this problem, i have the counter follow what ever the index is. Why? Because now it starts counting from the same position the index is located at. Is it larger then only 1 number after it? Than counter will do +1, and you have it's new position!  
<img src="pictures/Array_4.png" width="500">

The code so far:  
``` 
do{
    for (int j = index + 1; j < n; j++) {
        if(values[index] > values[j]) {
            counter += 1;
            mustSwap = true;
        }
    }
    if(mustSwap == true) {
        temp = values[counter];
        values[counter] = values[index];
        values[index] = temp;

        counter = index;
        mustSwap = false;
    }
    else {
        index += 1;
        counter = index;
    }

    if(index == n) {
        arrayIsSorted = true;
    }
}
while(arrayIsSorted == false);
```

### Duplicates Where Do I Put You

Was that the last problem solved? No, we have more we need to tackle.
While i was happily testing my code, with larger and larger arrays, and different values, including negative numbers. All was well...until it wasn't.

Why is it taking so long?  
It's not ending...?  
Ahh duplicates! He keeps swapping 2 of the same numbers. Where do i put you? My duplicate number.

What i hadn't thought about yet was, what is going to happen if the 2 numbers we want to swap, are the same number. For example, if we have two 5's in out array, and lets say we put number 5 at index 3, where do we put the second 5? At index 2? At index 4? But the other values, they also need a place? What if we got a 6 after a 5? Oh no, i thought. Is this the end of my algorithm? Will it not hold up?

After a good night of sleep, and some more pondering. I found the answer. It is easier than i expected at first.

My first thought was to put the second 5 (to stay with out example) at the same position -1. So this would be 1 position lower than the other 5 (index 2). This would ofcourse not work, because where would we put the number that is lower than 5? We have taken it's spot for a duplicate. And worse, what if we have two number 1's! We cannot go into a negative index. This idea would not work.

So, if i cannot go a position lower. I can, ofcourse, not go a position higher aswell right? After all, we would first take the spot, of any number 6 and we can't go out of bounds at the end of our array. This would cause an error to.  
But, thats not whats happening?  
<img src="pictures/Array_5.png" width="500">

**It's the amount of numbers we have!**  
Silly me. Ofcourse we can put the duplicate number AFTER it's original! In our example, this would mean we put the first 5, at index 3, and our second one at index 4.
To know why, we just need to count.

Lets take number 6, this number is higher than how many of the numbers in the picture above? It is higher than 5 other numbers, these are: 1,3,4,5,5.  
So, if we follow our logic of our counter, the number 6 should be at index 5. And if you look closely, we already have a 5 at index 3, because it's higher than only 3 other numbers. So that leaves index 4 "empty" right? Well i guess thats the perfect spot for out duplicate number 5 than!  
<img src="pictures/Array_6.png" width="500">

And that is how i solved the duplicate problem. No matter how many duplicates there are, if an array has a length of 10, you need to sort all of the 10 numbers. And they will all fit, even the duplicates.  

Below the code changes. That checks or the numbers are the same, and if they are we add 1 spot towards the right to it. We keep doing it, for every single duplicate.
``` 
if(values[index] == values[counter]) {
    int indexPlacesTowardsRight = 1;

    while(values[index] == values[counter + indexPlacesTowardsRight]) {
        indexPlacesTowardsRight += 1;
    }

    temp = values[counter + indexPlacesTowardsRight];
    values[counter + indexPlacesTowardsRight] = values[index];
    values[index] = temp;
}
else {
    temp = values[counter];
    values[counter] = values[index];
    values[index] = temp;
}
```

And now we are don...e?

### The Last Change

You thought we where done? Surprise! We have 1 left.  
You see, what happens if the array is...empty?

Well i won't bore you to much longer, with this wall of text.
The answer is simple, check wether the index, is the same length or larger then the array itself.
``` 
if(index == n || index > n) {
    arrayIsSorted = true;
}
```

And with that, we are truly done.  
I thank you for reading this. And hope you have enjoyed it as much as i have enjoyed making it.  
Please take a look at the code in the "DirectIndexSort.java" file, which is the final version.