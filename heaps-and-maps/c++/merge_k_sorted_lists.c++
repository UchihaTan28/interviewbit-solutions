ListNode* Solution::mergeKLists(vector<ListNode*> &A) {
    priority_queue<int, vector<int>, greater<int>> pq;
    ListNode * temp;
    
    for(ListNode* i:A){
        temp = i;
        while(temp != nullptr){
            pq.push(temp->val); temp = temp->next;
        }
    }
    
    // ListNode *head(0); -> this causes error
    ListNode *head = new ListNode(0);
    temp = head;
    while(!pq.empty()){
        int topV = pq.top(); pq.pop();
        temp->next = new ListNode (topV);
        temp = temp->next;
    }
    return head->next;
}