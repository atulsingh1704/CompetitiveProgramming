#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int M, N;
    cin >> M >> N;
    vector<string> board(M);
    for (int i = 0; i < M; i++) {
        cin >> board[i];
    }

    // If the starting cell is a wall, robot can't move at all.
    if (board[0][0] == 'X') {
        cout << 0 << "\n";
        return 0;
    }

    vector<vector<bool>> visited(M, vector<bool>(N, false));
    queue<pair<int,int>> q;
    q.emplace(0, 0);
    visited[0][0] = true;
    int reachable = 1;

    // 4‐directional moves: up, down, left, right
    const int dx[4] = { -1, +1,  0,  0 };
    const int dy[4] = {  0,  0, -1, +1 };

    while (!q.empty()) {
        auto [x, y] = q.front();
        q.pop();
        for (int d = 0; d < 4; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];
            if (nx >= 0 && nx < M && ny >= 0 && ny < N
                && !visited[nx][ny]
                && board[nx][ny] == 'O') {
                visited[nx][ny] = true;
                q.emplace(nx, ny);
                ++reachable;
            }
        }
    }

    cout << reachable << "\n";
    return 0;
}

Ques 2, telegram se manga hu londe se ek aur se bola hai chala hai , par maa kasam ni kha raha 🙂