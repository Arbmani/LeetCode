#include "iostream"

#include <vector>

using namespace std;

template<typename T>
ostream& operator<<(ostream& os, vector<T> vec){
    os << "[";
    for (int i = 0; i < vec.size(); i++){
        os << vec[i];
        if (i + 1 < vec.size()) os << ", ";
    }
    os << "]";
    return os;
}

/*

You are given an integer n indicating the number of people in a network. 
Each person is labeled from 0 to n - 1.

You are also given a 0-indexed 2D integer array restrictions, 
where restrictions[i] = [xi, yi] means that person xi and person yi 
cannot become friends, either directly or indirectly through other people.

Initially, no one is friends with each other. 
You are given a list of friend requests as a 0-indexed 2D integer array requests, 
where requests[j] = [uj, vj] is a friend request between person uj and person vj.

A friend request is successful if uj and vj can be friends. 
Each friend request is processed in the given order (i.e., requests[j] occurs before requests[j + 1]),
and upon a successful request, uj and vj become direct friends for all future friend requests.

Return a boolean array result, where each result[j] is true if the jth friend request is successful or false if it is not.

Note: If uj and vj are already direct friends, the request is still successful.


*/

class UnionFind{
private:
    vector<int> rank;
    vector<int> parent;
public:
    UnionFind(int n){
        for (int i = 0; i < n; i++){
            rank.push_back(1);
            parent.push_back(i);
        }
    }

    int find(int node){
        if (node != parent[node]) parent[node] = find(parent[node]);
        return parent[node];
    }

    void unite(int left, int right){
        int lRoot = find(left);
        int rRoot = find(right);
        if (lRoot == rRoot) return;
        if (rank[rRoot] > rank[lRoot]) swap(lRoot, rRoot);
        rank[lRoot]  += rank[rRoot];
        parent[rRoot] = lRoot;
    }


};


class Solution {
public:
    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions, vector<vector<int>>& requests) {

        UnionFind uf(n);
        vector<bool> ans;
        for (auto&row : requests){
            int u = row[0];
            int v = row[1];

            int uRoot = uf.find(u);
            int vRoot = uf.find(v);
            
            if (uRoot == vRoot){
                ans.push_back(true);
                continue;
            }
            bool illegal = false;

            for (auto& row : restrictions){
                int xRoot = uf.find(row[0]);
                int yRoot = uf.find(row[1]);
                if ((xRoot == uRoot && yRoot == vRoot) || 
                    (xRoot == vRoot && yRoot == uRoot)) {
                    illegal = true;
                    break;
                }
            }
            if (illegal) ans.push_back(false);
            else{
                ans.push_back(true);
                uf.unite(u ,v);
            }
        }

        return ans;
    }
};


int main(){
    Solution s;

    vector<vector<int>> restrictions1 = {{0, 1}};
    vector<vector<int>> restrictions2 = {{0, 1}};
    vector<vector<int>> restrictions3 = {{0,1}, {1, 2}, {2, 3}};


    vector<vector<int>> requests1 = {{0, 2}, {2, 1}};
    vector<vector<int>> requests2 = {{1, 2}, {0,2}};
    vector<vector<int>> requests3 = {{0,4}, {1,2}, {3,1}, {3,4}};

    cout << "\nWant : [true,false]\nWas  : " << boolalpha << s.friendRequests(3, restrictions1, requests1) << endl;
    cout << "\nWant : [true,false]\nWas  : " << boolalpha << s.friendRequests(3, restrictions2, requests2) << endl;
    cout << "\nWant : [true,false,true,false]\nWas  : " << boolalpha << s.friendRequests(5, restrictions3, requests3) << endl;


    return 0;
}