int count = 0; // Biến đếm dùng để kiểm soát số lần thăm đỉnh

// Hàm duyệt theo chiều sâu đệ quy từ đỉnh k
void depth2(boolean[] visited, int k, RandomAccessFile f) throws Exception {
    count++;
    if (count >= 3 && count <= 6) {
        fvisit(k, f); // Ghi thông tin các đỉnh được thăm từ lần thứ 3 đến 6
    }
    visited[k] = true;
    for (int i = 0; i < n; i++) {
        if (!visited[i] && a[k][i] > 0) {
            depth2(visited, i, f);
        }
    }
}

// Hàm khởi tạo mảng visited và gọi hàm depth2 chính
void depth2(int k, RandomAccessFile f) throws Exception {
    boolean[] visited = new boolean[20];
    int i;
    for (i = 0; i < n; i++) {
        visited[i] = false;
    }
    depth2(visited, k, f);
    for (i = 0; i < n; i++) {
        if (!visited[i]) {
            depth2(visited, i, f);
        }
    }
}

// Gọi hàm dijkstra để tìm đường đi ngắn nhất từ đỉnh 1 đến 5 và 0 đến 6
List<String> list1 = dijkstra(1, 5);
f.writeBytes(list1.get(0) + "\r\n"); // Ghi đường đi
List<String> list2 = dijkstra(0, 6);
f.writeBytes(list2.get(0) + "\r\n");
f.writeBytes(list2.get(1) + "\r\n"); // Ghi thông tin đỉnh gần cuối đường đi

// Hàm Dijkstra tìm đường đi ngắn nhất từ đỉnh fro đến đỉnh to
List<String> dijkstra(int fro, int to) {
    String s1 = "", s2 = "";
    List<String> list = new ArrayList<>();
    List<Integer> selecteds = new ArrayList<>();
    int INF = 99;
    boolean[] S = new boolean[n];
    int[] d = new int[n]; // khoảng cách từ gốc đến đỉnh
    int[] p = new int[n]; // lưu lại đường đi ngắn nhất
    int i, j, k, min;

    for (i = 0; i < n; i++) {
        S[i] = false;
        d[i] = a[fro][i];
        p[i] = fro;
    }

    S[fro] = true;
    selecteds.add(fro);

    // Thuật toán chính của Dijkstra
    while (true) {
        min = INF;
        k = -1;
        for (i = 0; i < n; i++) {
            if (S[i]) continue;
            if (d[i] < min) {
                min = d[i];
                k = i;
            }
        }
        if (k == -1) {
            System.out.println("No solution");
            return list;
        }

        S[k] = true;
        selecteds.add(k);
        if (k == to) break;

        for (i = 0; i < n; i++) {
            if (S[i]) continue;
            if (d[i] > d[k] + a[k][i]) {
                d[i] = d[k] + a[k][i];
                p[i] = k;
            }
        }
    }

    // Truy vết đường đi bằng Stack
    System.out.println("The shortest distance is " + d[to]);
    System.out.println("The path is:");
    i = to;
    Stack s = new Stack();
    s.push(i);
    while (true) {
        i = p[i];
        s.push(i);
        if (i == fro) break;
    }

    // Lấy đường đi từ Stack ra
    i = s.pop();
    s1 += v[i];
    while (!s.isEmpty()) {
        i = s.pop();
        s1 += " " + v[i];
    }

    // Lấy 3 đỉnh cuối được chọn trong selecteds để ghi log
    for (i = selecteds.size() - 3; i < selecteds.size(); i++) {
        int index = selecteds.get(i);
        s2 += " " + v[index] + "-" + d[index];
    }

    list.add(s1);
    list.add(s2.trim());
    return list;
}

// Hàm duyệt theo chiều rộng từ đỉnh i, sử dụng Queue
void breadth1(boolean[] en, int i, RandomAccessFile f) throws Exception {
    Queue q = new Queue();
    int r, j;
    q.enqueue(i);
    en[i] = true;
    while (!q.isEmpty()) {
        r = q.dequeue();
        count++;
        if (count >= 3 && count <= 7) {
            fvisitDeg1(r, f); // Ghi ra đỉnh và bậc của đỉnh
        }
        for (j = 0; j < n; j++) {
            if (!en[j] && a[r][j] > 0) {
                q.enqueue(j);
                en[j] = true;
            }
        }
    }
}

// Hàm khởi tạo mảng en và gọi breadth1
void breadth1(int k, RandomAccessFile f) throws Exception {
    boolean[] en = new boolean[20];
    int i;
    for (i = 0; i < n; i++) {
        en[i] = false;
    }
    breadth1(en, k, f);
    for (i = 0; i < n; i++) {
        if (!en[i]) {
            breadth1(en, i, f);
        }
    }
}

// Ghi thông tin đỉnh và bậc của đỉnh vào file
void fvisitDeg1(int i, RandomAccessFile f) throws Exception {
    int degree = deg(i);
    f.writeBytes("  " + v[i] + "(" + degree + ")");
}

// Tính bậc (số cạnh) của đỉnh i
int deg(int i) {
    int s = 0;
    for (int j = 0; j < n; j++) {
        s += a[i][j];
    }
    s += a[i][i]; // Tính cả vòng lặp tại đỉnh
    return s;
}

// Phiên bản khác của thuật toán Dijkstra, ghi trực tiếp kết quả vào file
void dijkstra(int fro, int to, RandomAccessFile f) throws Exception {
    int INF = 999;
    boolean[] S = new boolean[n];
    int[] d = new int[n];
    int[] p = new int[n];

    for (int i = 0; i < n; i++) {
        S[i] = false;
        d[i] = a[fro][i];
        p[i] = fro;
    }

    ArrayList<Integer> ss = new ArrayList<>();
    S[fro] = true;
    ss.add(fro);

    int k, t;
    while (true) {
        k = -1;
        t = INF;
        for (int i = 0; i < n; i++) {
            if (S[i]) continue;
            if (d[i] < t) {
                k = i;
                t = d[i];
            }
        }
        if (k == -1) return;
        S[k] = true;
        ss.add(k);
        if (k == to) break;

        for (int i = 0; i < n; i++) {
            if (S[i]) continue;
            if (d[i] > d[k] + a[k][i]) {
                d[i] = d[k] + a[k][i];
                p[i] = k;
            }
        }
    }

    // Truy vết đường đi ngược lại từ đích về gốc
    Stack s = new Stack();
    int x = to;
    while (true) {
        s.push(x);
        if (x == fro) break;
        x = p[x];
    }

    ArrayList<Integer> pp = new ArrayList<>();
    while (!s.isEmpty()) {
        x = s.pop();
        pp.add(x);
    }

    // In ra các đỉnh đã chọn theo thứ tự
    for (int i = 0; i < n; i++) {
        if (ss[i] == -1) break;
        else f.writeBytes(v[ss[i]] + "   ");
    }
    f.writeBytes("\r\n");

    // In đường đi từ fro đến to
    f.writeBytes("" + v[pp.get(0)]);
    for (int i = 1; i < pp.size(); i++) f.writeBytes("   " + v[pp.get(i)]);
    f.writeBytes("\r\n");

    // In khoảng cách tại mỗi đỉnh
    f.writeBytes("" + d[pp.get(0)]);
    for (int i = 1; i < pp.size(); i++) f.writeBytes("   " + d[pp.get(i)]);
    f.writeBytes("\r\n");
}