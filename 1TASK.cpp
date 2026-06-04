#include <iostream>

using namespace std;

class VectorULong {
private:
    unsigned long* data;
    int size;

public:
    static int State;
    static int objects;

    VectorULong(int s = 1, unsigned long value = 0) {
        size = s;

        data = new unsigned long[size];

        for (int i = 0; i < size; i++) {
            data[i] = value;
        }

        objects++;
    }

    VectorULong(const VectorULong& v) {
        size = v.size;

        data = new unsigned long[size];

        for (int i = 0; i < size; i++) {
            data[i] = v.data[i];
        }

        objects++;
    }

    ~VectorULong() {
        delete[] data;
        objects--;
    }

    VectorULong operator+(const VectorULong& v) {

        VectorULong t(size);

        for (int i = 0; i < size; i++) {
            t.data[i] = data[i] + v.data[i];
        }

        return t;
    }

    VectorULong operator-(const VectorULong& v) {

        VectorULong t(size);

        for (int i = 0; i < size; i++) {
            t.data[i] = data[i] - v.data[i];
        }

        return t;
    }

    VectorULong& operator++() {

        for (int i = 0; i < size; i++) {
            ++data[i];
        }

        return *this;
    }

    unsigned long& operator[](int index) {

        if (index >= 0 && index < size) {
            return data[index];
        }

        State = -1;

        return data[size - 1];
    }

    friend ostream& operator<<(ostream& out,
                               const VectorULong& v) {

        for (int i = 0; i < v.size; i++) {
            out << v.data[i] << " ";
        }

        return out;
    }
};

int VectorULong::State = 0;
int VectorULong::objects = 0;

int main() {

    VectorULong v1(3, 5);
    VectorULong v2(3, 2);

    VectorULong v3 = v1 + v2;

    cout << "v1: " << v1 << endl;
    cout << "v2: " << v2 << endl;
    cout << "v3: " << v3 << endl;

    ++v1;

    cout << "++v1: " << v1 << endl;

    return 0;
