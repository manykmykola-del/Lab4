#include <iostream>
#include <string>

using namespace std;

class Product {
private:
    string name;
    int number;

public:
    static int CodeError;

    Product(string n = "", int num = 0) {
        name = n;
        number = num;
    }

    string getName() {
        return name;
    }

    int getNumber() {
        return number;
    }

    friend ostream& operator<<(ostream& out,
                               const Product& p) {

        out << "Name: " << p.name << endl;
        out << "Inventory number: "
            << p.number << endl;

        return out;
    }

    friend istream& operator>>(istream& in,
                               Product& p) {

        cout << "Enter product name: ";
        in >> p.name;

        cout << "Enter inventory number: ";
        in >> p.number;

        return in;
    }
};

int Product::CodeError = 0;

class Storage {
private:
    Product* arr;
    int size;

public:

    Storage(int s) {
        size = s;
        arr = new Product[size];
    }

    ~Storage() {
        delete[] arr;
    }

    void createSet() {

        for (int i = 0; i < size; i++) {

            cout << endl;
            cout << "Product "
                 << i + 1
                 << ":" << endl;

            cin >> arr[i];
        }
    }

    Product& operator[](string name) {

        for (int i = 0; i < size; i++) {

            if (arr[i].getName() == name) {

                Product::CodeError = 0;

                return arr[i];
            }
        }

        Product::CodeError = -1;

        return arr[size - 1];
    }

    Product& operator()(int num) {

        for (int i = 0; i < size; i++) {

            if (arr[i].getNumber() == num) {

                Product::CodeError = 0;

                return arr[i];
            }
        }

        Product::CodeError = -1;

        return arr[size - 1];
    }

    friend ostream& operator<<(ostream& out,
                               const Storage& s) {

        for (int i = 0; i < s.size; i++) {

            out << endl;
            out << "Product "
                << i + 1
                << ":" << endl;

            out << s.arr[i];
        }

        return out;
    }
};

int main() {

    Storage warehouse(2);

    warehouse.createSet();

    cout << endl;
    cout << "All products:" << endl;

    cout << warehouse << endl;

    cout << endl;
    cout << "Search by name:" << endl;

    Product p1 = warehouse["Phone"];

    if (Product::CodeError == 0) {

        cout << p1 << endl;
    }
    else {

        cout << "Product not found!"
             << endl;
    }

    cout << endl;
    cout << "Search by number:" << endl;

    Product p2 = warehouse(101);

    if (Product::CodeError == 0) {

        cout << p2 << endl;
    }
    else {
        cout << "Product not found!"
             << endl;
    }
    system("pause");

    return 0;
}
