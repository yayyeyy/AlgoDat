# stack

Array-based Stack (LIFO) implementation and an Infix-to-Postfix converter.

## Files
| File | Purpose |
| :--- | :--- |
| `CustomStack.java` | Array-based `char` stack implementing `StackADT` |
| `InfixToPostfix.java` | Converts infix math expressions to postfix using `CustomStack` |

## Design
- Uses a `char[] data` array and a `top` index initialized to `-1`.
- Follows the **LIFO (Last In, First Out)** principle.
- `InfixToPostfix` handles operator precedence (`^` > `*`/`/` > `+`/`-`) and parentheses.

## Public API
### `CustomStack`
| Method | Description | Complexity |
| :--- | :--- | :--- |
| `CustomStack(int size)` | Creates a stack with the given capacity | O(1) |
| `void push(char value)` | Pushes a character onto the top | O(1) |
| `char pop()` | Removes and returns the top character (`\0` if empty) | O(1) |
| `char peek()` | Returns the top character without removing it | O(1) |
| `boolean isEmpty()` | Checks whether `top == -1` | O(1) |

### `InfixToPostfix`
| Method | Description | Complexity |
| :--- | :--- | :--- |
| `static String convert(String infix)` | Converts an infix expression (e.g. `A+B*C`) to postfix (`ABC*+`) | O(n) |

## Demo
See `../demo/MainDemo.java`.
