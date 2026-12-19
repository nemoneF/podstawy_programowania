//https://www.codewars.com/kata/576bb71bbbcf0951d5000044/train/cpp

#include <vector>
using namespace std;

vector<int> countPositivesSumNegatives(vector<int> input)
{
    if (input.empty())
        return {};

    int count = 0;
    int sum = 0;

    for (int num : input)
    {
        if (num > 0)
            count++;
        else if (num < 0)
            sum += num;
    }

    return {count, sum};
}
