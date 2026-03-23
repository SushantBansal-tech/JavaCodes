#include <iostream>
#include <vector>
#include <algorithm>
#define int long long
using namespace std;

// Predefined function to read the array of cans
void readArray(vector<int>& arr, int n) {
    for (int i = 0; i < n; i++) {
        cin >> arr[i];
    }
}

// Predefined function to sort the array
void sortArray(vector<int>& arr) {
    sort(arr.begin(), arr.end());
}

// Predefined function to calculate the minimum button presses
int calculateMinPresses(vector<int>& cansInSlots, int slots, int requiredCans) {
    int buttonPresses = 0;
    for (int i = 0; i < slots; i++) {
        // If remaining slots can give the required k cans, just take that
        if (cansInSlots[i] * (slots - i) >= requiredCans) {
            buttonPresses += requiredCans;
            break;
        } else {
            buttonPresses += cansInSlots[i] + 1;  // 1 extra for the guaranteed can
            requiredCans -= cansInSlots[i];  // Decrease required cans
        }
    }
    return buttonPresses;
}

signed main() {
    int testCases;
    cin >> testCases;

    while (testCases--) {
        int slots, requiredCans;
        cin >> slots >> requiredCans;

        vector<int> cansInSlots(slots);
        readArray(cansInSlots, slots);  // Call predefined function to read array

        sortArray(cansInSlots);  // Call predefined function to sort array

        int result = calculateMinPresses(cansInSlots, slots, requiredCans);  // Call predefined function
        cout << result << endl;
    }

    return 0;
}
