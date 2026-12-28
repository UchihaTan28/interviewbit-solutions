#include <iostream>
#include <vector>
#include <queue>
#include <algorithm>

using namespace std;

int Solution::solve(vector<vector<int> > &intervals) {
    
    if (intervals.empty()) return 0;

    // Sort the intervals by start time
    sort(intervals.begin(), intervals.end());

    // Min-Heap to keep track of the end times of the meetings
    priority_queue<int, vector<int>, greater<int>> minHeap;

    // Add the first meeting's end time to the heap
    minHeap.push(intervals[0][1]);

    // Iterate over the remaining meetings
    for (int i = 1; i < intervals.size(); i++) {
        // If the room due to free up the earliest is free before the current meeting starts
        if (intervals[i][0] >= minHeap.top()) {
            minHeap.pop();  // Remove the room that's free
        }

        // Add the current meeting's end time to the heap
        minHeap.push(intervals[i][1]);
    }

    // The size of the heap is the number of rooms required
    return minHeap.size();
}

