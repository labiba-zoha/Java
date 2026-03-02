package finalexam;

public class fall22uniqueexp {
}
class ElementNotFoundException extends Exception {
    public ElementNotFoundException(String message) {
        super(message);
    }
}

class ArrayNotInitializeException extends Exception {
    public ArrayNotInitializeException(String message) {
        super(message);
    }
}

 class ArrayList {
    int[] arr;

    public boolean search(int element) throws ElementNotFoundException, ArrayNotInitializeException {
        if (arr == null) {
            throw new ArrayNotInitializeException("Array not initialized.");
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element) {
                return true; // Element found
            }
        }

        throw new ElementNotFoundException("Element " + element + " not found in the array.");
    }
}

