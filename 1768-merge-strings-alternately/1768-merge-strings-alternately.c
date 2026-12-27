

char* mergeAlternately(char* w1, char* w2) {
    int n = strlen(w1);
    int m = strlen(w2);
    int top = 0;
    int len = (n > m) ? n : m;
    char* arr = (char*)malloc(sizeof(char) * (n + m + 1));
    for (int i = 0; i < len; i++) {
        if (i < n) {
            arr[top++] = w1[i];
        }
        if (i < m) {
            arr[top++] = w2[i];
        }
    }
    arr[top] = '\0';
    return arr;
}