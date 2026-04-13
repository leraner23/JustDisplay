package org.work.Exception.CustomException;

// Why use RuntimeException not exception on Custom message?
// ==> reason is that the Exception is checked while runtime is unchecked. that means if we use the exception then
// every layer containing the checked exception need to have try catch or declare throw which is messy.

//Checked = Java says "you MUST deal with this right now"
//Unchecked = Java says "deal with it whenever and wherever makes sense"

public class DuplicateItemException extends RuntimeException {
    public DuplicateItemException(String message) {
        super(message); // why super(message) because the parent of our
                        // exception called RuntimeException has this constructor
    }
}
