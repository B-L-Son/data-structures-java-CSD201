  // Hàm chèn node mới vào cây theo giá trị của thuộc tính 'sail'
  void insert(String xSea, int xSail, int xPaddle) {
    if (xSea.charAt(0) == 'B') {
        return; // Không chèn nếu tên bắt đầu bằng 'B'
    }
    Node q = new Node(new Boat(xSea, xSail, xPaddle));
    if (isEmpty()) {
        root = q;
        return;
    }
    Node p = root;
    Node f = null; // f là cha của p
    while (p != null) {
        if (xSail == p.info.sail) {
            return; // Không chèn nếu trùng sail
        }
        f = p;
        if (xSail < p.info.sail) {
            p = p.left;
        } else {
            p = p.right;
        }
    }
    if (xSail < f.info.sail) {
        f.left = q;
    } else {
        f.right = q;
    }
}

Node p_3 = null;
int count = 0;

// Hàm đếm số node trong cây
int count(Node p) {
    if (p == null) return 0;
    int k = count(p.left);
    int h = count(p.right);
    return k + h + 1;
}

// Duyệt hậu tự, tìm node thứ 5 trong hậu tự
void postOrder1(Node p, RandomAccessFile f) throws Exception {
    if (p == null) return;
    postOrder1(p.left, f);
    postOrder1(p.right, f);
    count++;
    if (count == 5) {
        p_3 = p;
        return;
    }
}

// Xóa node theo phương pháp sao chép (copying)
void deleteByCopy(Node x) {
    Node f = null, p = root;
    while (p != null) {
        if (p.info.volume == x.info.volume) break;
        f = p;
        if (x.info.volume < p.info.volume) p = p.left; else p = p.right;
    }
    if (p == null) return; // Không tìm thấy node

    // Trường hợp node là lá
    if (p.left == null && p.right == null) {
        if (f == null) root = null;
        else if (p == f.left) f.left = null; else f.right = null;
    }
    // Node chỉ có con trái
    else if (p.left != null && p.right == null) {
        if (f == null) root = p.left;
        else if (p == f.left) f.left = p.left; else f.right = p.left;
    }
    // Node chỉ có con phải
    else if (p.left == null && p.right != null) {
        if (f == null) root = p.right;
        else if (p == f.left) f.left = p.right; else f.right = p.right;
    }
    // Node có cả 2 con
    else {
        Node q = p.left;
        Node frp = null, rp = q;
        while (rp.right != null) {
            frp = rp;
            rp = rp.right;
        }
        p.info = rp.info;
        if (frp == null) p.left = q.left; else frp.right = rp.left;
    }
}

// Xóa node bất kỳ (gọi hàm deleteByCopying nếu có 2 con)
void delete(Node x) {
    if (isEmpty()) return;
    Node p = root, f = null;
    while (p != null) {
        if (p.info == x.info) break;
        f = p;
        if (p.info.rate > x.info.rate)
            p = p.left;
        else
            p = p.right;
    }
    if (p == null) return;

    if (p.left == null && p.right == null) {
        if (f == null) root = null;
        else if (f.left == p) f.left = null; else f.right = null;
    } else if (p.left != null && p.right == null) {
        if (f == null) root = p.left;
        else if (f.left == p) f.left = p.left; else f.right = p.left;
    } else if (p.left == null && p.right != null) {
        if (f == null) root = p.right;
        else if (f.left == p) f.left = p.right; else f.right = p.right;
    } else {
        deleteByCopying(p);
    }
}

// Xóa node có 2 con bằng cách sao chép node phải nhất bên trái
void deleteByCopying(Node p) {
    Node rightMost = p.left, f = null;
    while (rightMost.right != null) {
        f = rightMost;
        rightMost = rightMost.right;
    }
    p.info = rightMost.info;
    if (f == null)
        p.left = rightMost.left;
    else
        f.right = rightMost.left;
}

// Xóa node bằng cách trộn cây con trái và phải
void deleteByMerging(Node p) {
    Node father = getParent(p);
    if (father == null) {
        if (p.value != root.value) return;
        if (root.left == null) {
            root = root.right;
            return;
        }
        if (root.left.right == null) {
            root.left.right = root.right;
            root = root.left;
            return;
        }
        Node q = root.left;
        while (q.right != null) {
            q = q.right;
        }
        q.right = p.right;
        root = p.left;
        return;
    }
    if (p.left == null) {
        if (p.value < father.value) father.left = p.right;
        else father.right = p.right;
        return;
    }
    Node q = p.left;
    while (q.right != null) q = q.right;
    q.right = p.right;
    if (p.value < father.value) father.left = p.left;
    else father.right = p.left;
}

// Xoay phải node p
void rotateRight(Node p) {
    if (p == null || p.left == null) return;
    Node c = p.left;
    p.left = c.right;
    c.right = p;
    Node father = getParent(p);
    if (father == null) root = c;
    else {
        if (father.info.value > p.info.value) father.left = c;
        else father.right = c;
    }
}

// Xoay trái node p
void rotateLeft(Node p) {
    if (p == null || p.right == null) return;
    Node c = p.right;
    p.right = c.left;
    c.left = p;
    Node father = getParent(p);
    if (father == null) root = c;
    else {
        if (father.info.value > p.info.value) father.left = c;
        else father.right = c;
    }
}

// Tìm node cha của p
Node getParent(Node p) {
    if (p == root) return null;
    Node father = null, cu = root;
    while (cu != null && cu.info.value != p.info.value) {
        father = cu;
        if (cu.info.value < p.info.value) cu = cu.right; else cu = cu.left;
    }
    return cu == null ? null : father;
}

// Tính chiều cao của cây (hoặc node p)
int height(Node p) {
    if (p == null) return 0;
    int leftHeight = height(p.left);
    int rightHeight = height(p.right);
    return Math.max(leftHeight, rightHeight) + 1;
}

// Tìm node có giá lớn nhất
Node findNode(Node p, RandomAccessFile f) throws Exception {
    Node c = null;
    if (p == null) return null;
    Queue q = new Queue();
    q.enqueue(p);
    Node r;
    max = root.info.price;
    while (!q.isEmpty()) {
        r = q.dequeue();
        if (r.info.price > max) {
            max = r.info.price;
            c = r;
        }
        if (r.left != null) q.enqueue(r.left);
        if (r.right != null) q.enqueue(r.right);
    }
    return c;
}

// Tìm node có 2 con và giá nhỏ hơn 7
Node findNodeWithTwoChildren(Node p) throws Exception {
    Queue queue = new Queue();
    if (isEmpty()) return null;
    queue.enqueue(root);
    while (!queue.isEmpty()) {
        Node node = queue.dequeue();
        if (node.left != null && node.right != null && node.info.price < 7) return node;
        if (node.left != null) queue.enqueue(node.left);
        if (node.right != null) queue.enqueue(node.right);
    }
    return null;
}