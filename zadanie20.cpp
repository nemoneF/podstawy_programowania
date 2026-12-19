//https://www.codewars.com/kata/56a921fa8c5167d8e7000053/train/cpp

#include <string>
#include <regex>
using namespace std;

bool password(const string &str)
{
    return str.length() >= 8 &&
           regex_search(str, regex("[A-Z]")) &&
           regex_search(str, regex("[a-z]")) &&
           regex_search(str, regex("[0-9]"));
}
