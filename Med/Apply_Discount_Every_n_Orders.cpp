#include "vector"
#include "iostream"
#include "unordered_map"
#include <unordered_map>

using namespace std;

/*

There is a supermarket that is frequented by many customers. 
The products sold at the supermarket are represented as two parallel integer 
arrays products and prices, where the ith product has an ID of products[i] and a price of prices[i].

When a customer is paying, their bill is represented as two parallel integer arrays product and amount, 
where the jth product they purchased has an ID of product[j], 
and amount[j] is how much of the product they bought. 
Their subtotal is calculated as the sum of each amount[j] * (price of the jth product).

The supermarket decided to have a sale. 
Every nth customer paying for their groceries will be given a percentage discount. 
The discount amount is given by discount, where they will be given discount percent 
off their subtotal. More formally, if their subtotal is bill, then they would actually pay bill * ((100 - discount) / 100).

*/

//  Implement the Cashier class:
class Cashier {
private:
    int n;
    int counter; 
    int discount;
    unordered_map<int, int> prices;


public:
    //  Cashier(int n, int discount, int[] products, int[] prices) Initializes the object with n, 
    //  the discount, and the products and their prices.
    Cashier(int n, int discount, vector<int>& products, vector<int>& prices) : n(n), counter(0), discount(discount) {
        for (int i = 0; i < prices.size(); i++){
            this->prices[products[i]] = prices[i];
        }
    }
    
    //  double getBill(int[] product, int[] amount) Returns the final total of the bill with the discount applied (if any). 
    //  Answers within 10-5 of the actual value will be accepted.
    double getBill(vector<int> product, vector<int> amount) {
        double ans = 0;
        counter++;
        for (int i = 0; i < product.size(); i++){
            ans += amount[i] * prices[product[i]];
        }

        if (counter == n){
            counter = 0;
            ans *= ((double)(100 - discount) / 100);
        }

        return ans;        
    }
};

int main(){
    vector<int> products1   = {1,2,3,4,5,6,7};
    vector<int> prices1     = {100,200,300,400,300,200,100};

    Cashier c(3, 50, products1, prices1);

    vector<int> product1 = {1, 2};
    vector<int> amount1  = {1, 2};

    vector<int> product2 = {3, 7};
    vector<int> amount2  = {10, 10};


    vector<int> product3 = {1,2,3,4,5,6,7};
    vector<int> amount3  = {1,1,1,1,1,1, 1};


    vector<int> product4 = {4};
    vector<int> amount4  = {10};


    vector<int> product5 = {7, 3};
    vector<int> amount5  = {10, 10};


    vector<int> product6 = {7,5,3,1,6,4,2};
    vector<int> amount6  = {10,10,10,9,9,9,7};

    vector<int> product7 = {2,3,5};
    vector<int> amount7  = {5,3,2};


    cout << "\nWant : 500.0\nWas  : " << c.getBill(product1, amount1) << endl;
    cout << "\nWant : 4000.0\nWas  : " << c.getBill(product2, amount2) << endl;
    cout << "\nWant : 800.0\nWas  : " << c.getBill(product3, amount3) << endl;
    cout << "\nWant : 4000.0\nWas  : " << c.getBill(product4, amount4) << endl;
    cout << "\nWant : 4000.0\nWas  : " << c.getBill(product5, amount5) << endl;
    cout << "\nWant : 7350.0\nWas  : " << c.getBill(product6, amount6) << endl;
    cout << "\nWant : 2500.0\nWas  : " << c.getBill(product7, amount7) << endl;

    return 0;
}