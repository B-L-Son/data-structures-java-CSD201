 /**
     * Thêm phần tử vào cuối danh sách.
     * @param x đối tượng Boat cần thêm
     */
    void addLast(Boat x) {
        Node node = new Node(x);
        if (head == null) {
            head = tail = node;
            return;
        }
        tail.next = node;
        tail = node;
    }

    /**
     * Thêm phần tử vào đầu danh sách.
     * @param x đối tượng Boat cần thêm
     */
    void addFirst(Boat x) {
        head = new Node(x, head);
        if (tail == null) {
            tail = head;
        }
    }

    /**
     * Chèn phần tử vào vị trí thứ post (tính từ 1).
     * @param x đối tượng Boat cần chèn
     * @param post vị trí cần chèn
     */
    void insertPosition(Boat x, int post) {
        if (isEmpty()) {
            head = tail = new Node(x);
            return;
        }
        int count = 1;
        Node p = head;
        while (p != null && count < post) {
            p = p.next;
            count++;
        }
        if (p == null) return; // Vị trí vượt giới hạn
        Node sert = new Node(x);
        sert.next = p.next;
        p.next = sert;
        if (sert.next == null) tail = sert;
    }

    /**
     * Xóa phần tử đầu tiên của danh sách.
     */
    void removeFirst() {
        if (isEmpty()) return;
        head = head.next;
        if (head == null) tail = null;
    }

    /**
     * Xóa một node cụ thể khỏi danh sách.
     * @param q node cần xóa
     */
    void remove(Node q) {
        if (isEmpty() || q == null) return;
        if (q == head) {
            removeFirst();
            return;
        }
        Node f = head;
        while (f != null && f.next != q) {
            f = f.next;
        }
        if (f == null) return;
        f.next = q.next;
        if (f.next == null) tail = f;
    }

    /**
     * Tìm node có giá trị radius lớn nhất.
     * @return node có radius lớn nhất
     */
    Node findMaxAge() {
        if (isEmpty()) return null;
        Node p = head, q = head;
        int max = p.info.radius;
        p = p.next;
        while (p != null) {
            if (p.info.radius > max) {
                max = p.info.radius;
                q = p;
            }
            p = p.next;
        }
        return q;
    }

    /**
     * Trả về node ở vị trí thứ k (bắt đầu từ 1).
     * @param k vị trí cần tìm
     * @return node tương ứng
     */
    Node pos(int k) {
        int i = 1;
        Node p = head;
        while (p != null) {
            if (i == k) return p;
            i++;
            p = p.next;
        }
        return null;
    }

    /**
     * Trả về số phần tử trong danh sách.
     * @return số lượng node
     */
    int size() {
        int i = 0;
        Node p = head;
        while (p != null) {
            i++;
            p = p.next;
        }
        return i;
    }

    /**
     * Sắp xếp danh sách con từ vị trí k đến h theo trường type tăng dần.
     * @param k vị trí bắt đầu
     * @param h vị trí kết thúc
     */
    void sort(int k, int h) {
        if (k > h) return;
        if (k < 1) k = 1;
        int n = size();
        if (h > n) h = n;
        Node u = pos(k);
        Node v = pos(h + 1);
        Node pi, pj;
        Book x;
        for (pi = u; pi != v; pi = pi.next) {
            for (pj = pi.next; pj != v; pj = pj.next) {
                if (pj.info.type < pi.info.type) {
                    x = pi.info;
                    pi.info = pj.info;
                    pj.info = x;
                }
            }
        }
    }

    /**
     * Đảo ngược thứ tự các node từ vị trí k đến h.
     * @param k vị trí bắt đầu
     * @param h vị trí kết thúc
     */
    void reverse(int k, int h) {
        if (k > h) return;
        int n = size();
        if (k < 0 || h > n - 1) return;
        Book[] a = toArray();
        int i = k, j = h;
        Book x;
        while (i < j) {
            x = a[i];
            a[i] = a[j];
            a[j] = x;
            i++;
            j--;
        }
        clear();
        for (i = 0; i < n; i++) {
            addLast(a[i]);
        }
    }

    /**
     * Chuyển danh sách sang mảng Book.
     * @return mảng Book[]
     */
    Book[] toArray() {
        int n = size();
        Book[] a = new Book[n];
        Node p = head;
        int i = 0;
        while (p != null) {
            a[i++] = new Book(p.info.title, p.info.price, p.info.type);
            p = p.next;
        }
        return a;
    }

    /**
     * Hoán đổi hai node đầu tiên có place bắt đầu bằng 'E' và 'G'.
     */
    void swap() {
        Node prev1 = null, prev2 = null, cur = head;
        Node p1 = null, p2 = null;
        while (cur != null) {
            if (cur.info.place.charAt(0) == 'E' && p1 == null) {
                p1 = cur;
            } else if (cur.info.place.charAt(0) == 'G' && p2 == null) {
                p2 = cur;
                break;
            }
            if (p1 == null) prev1 = cur;
            prev2 = cur;
            cur = cur.next;
        }
        if (p1 == null || p2 == null) return;
        if (prev1 != null) {
            prev1.next = p2;
        } else {
            head = p2;
        }
        if (prev2 != null) {
            prev2.next = p1;
        } else {
            head = p1;
        }
        Node temp = p1.next;
        p1.next = p2.next;
        p2.next = temp;
    }

    /**
     * Kiểm tra danh sách có rỗng không.
     * @return true nếu rỗng
     */
    boolean isEmpty() {
        return head == null;
    }

    /**
     * Xóa toàn bộ danh sách.
     */
    void clear() {
        head = tail = null;
    }

    /**
     * Tìm node đầu tiên có desert trùng với chuỗi nhập vào.
     * @param desert tên desert cần tìm
     * @return node tìm được
     */
    Node findNodeWithDesert(String desert) {
        Node p = head;
        while (p != null) {
            if (p.info.desert.equals(desert)) {
                return p;
            }
            p = p.next;
        }
        return null;
    }

    /**
     * Đảo ngược phần danh sách sau node p.
     * @param p node gốc, đảo ngược từ p.next trở đi
     */
    void reverseAfterNode(Node p) {
        Node prev = null;
        Node curr = p.next;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        p.next = prev;
    }