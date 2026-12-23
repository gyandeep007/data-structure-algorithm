🔁 General Use Cases of dp[0] = 1
✅ 1. Climbing Stairs / Jump Game Variants
dp[0] = 1 → Base case: 1 way to be at the start.

Used when:

You're building from step 0 forward.

Steps are taken as "decisions", so start has 1 empty path.

✅ 2. Coin Change (Number of ways to make amount)
How many ways to make amount 0?


dp[0] = 1
for coin in coins:
for i in coin to amount:
dp[i] += dp[i - coin];
Why? There's exactly 1 way to make amount 0: choose no coins.

✅ 3. Subset Sum / Partition Problems
How many subsets sum up to 0?


dp[0] = 1
1 way: empty subset.

✅ 4. String Decomposition / Word Break
How many ways to break string into dictionary words?


dp[0] = true; // empty string is "breakable"
Base case to build from left to right.

✅ 5. Counting Sequences / Combinations
E.g., number of ways to reach a score N using certain moves:


dp[0] = 1 // One way to get score 0
🧠 Rule of Thumb
Set dp[0] = 1 when:

You're counting ways/paths/combinations.

The base case is an "empty" state.

You need an initial value to build further combinations from.

❗Be Careful
In minimization/maximization DP (like min cost), we often do:


dp[0] = 0
Because:

0 cost to reach the start.

We're not counting ways but computing minimum/maximum values.

✅ Summary
Problem Type	          Base Value	                 Why?
Count combinations	        dp[0] = 1	        One way to build from empty
Subset/Partition Sum	    dp[0] = 1	        One way: empty subset
Coin Change (Ways)	        dp[0] = 1	        One way: use no coins
String Split (WordBreak)	dp[0] = true	    Empty string is breakable
Min Cost problems	        dp[0] = 0	        Zero cost at the start