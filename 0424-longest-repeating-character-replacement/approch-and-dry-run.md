## Dry Run: `characterReplacement`

Let's dry run your `characterReplacement` code on a classic example that shows both window expansion and shrinking clearly:

**Input:** `s = "AABABBA"`, `k = 1`  
*(Length = 7, indices `0` to `6`)*

### Initial State
* `arr` = all zeros *(only tracking relevant letters `A` and `B` below)*
* `low = 0`, `maxFreq = 0`, `maxLen = 0`

### Step-by-Step Trace

| high | s[high] | arr (A, B) | maxFreq | Window [low..high] | len = high - low + 1 | len - maxFreq > k? | Action | maxLen |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :--- | :---: |
| 0 | `'A'` | `A:1, B:0` | 1 | `"A"` `[0..0]` | 1 | `1 - 1 = 0 > 1` (No) | Keep window | 1 |
| 1 | `'A'` | `A:2, B:0` | 2 | `"AA"` `[0..1]` | 2 | `2 - 2 = 0 > 1` (No) | Keep window | 2 |
| 2 | `'B'` | `A:2, B:1` | 2 | `"AAB"` `[0..2]` | 3 | `3 - 2 = 1 > 1` (No) | Keep window (1 replacement: `B → A`) | 3 |
| 3 | `'A'` | `A:3, B:1` | 3 | `"AABA"` `[0..3]` | 4 | `4 - 3 = 1 > 1` (No) | Keep window (1 replacement: `B → A`) | 4 |
| 4 | `'B'` | `A:3, B:2` | 3 | `"AABAB"` `[0..4]` | 5 | `5 - 3 = 2 > 1` (Yes) | Shrink: decrement `'A'` (`arr[A]=2`), `low=1`. Now window is `"ABAB"` (`len=4`, `4-3=1 <= 1`). | 4 |
| 5 | `'B'` | `A:2, B:3` | 3 | `"ABABB"` `[1..5]` | 5 | `5 - 3 = 2 > 1` (Yes) | Shrink: decrement `'A'` (`arr[A]=1`), `low=2`. Now window is `"BABB"` (`len=4`, `4-3=1 <= 1`). | 4 |
| 6 | `'A'` | `A:2, B:3` | 3 | `"BABBA"` `[2..6]` | 5 | `5 - 3 = 2 > 1` (Yes) | Shrink: decrement `'B'` (`arr[B]=2`), `low=3`. Now window is `"ABBA"` (`len=4`, `4-3=1 <= 1`). | 4 |

### Final Output
`return maxLen;` → **4** *(corresponding to `"AABA"` or `"BABB"`)*
