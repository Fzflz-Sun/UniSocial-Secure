package sorteddata.avltree;

import java.util.Comparator;

class AVLNodeFilled<T> extends AVLNode<T> {
	final AVLNode<T> left, right;
	final T value;
	private final int height, balance, size;

	public AVLNodeFilled(Comparator<T> comparator, T value, AVLNode<T> left, AVLNode<T> right) {
		super(comparator);
		this.value = value;
		this.left = left;
		this.right = right;
		this.size = left.size() + right.size() + 1;
		this.height = Math.max(left.height(), right.height())+1;

		// TODO: Overwrite the following line to correctly compute the tree's balance factor
		this.balance = left.height()-right.height();
	}

	public int height() {
		return height;
	}

	public int balanceFactor() {
		return balance;
	}
	public int size() {
		return size;
	}

	public String toString() {
		if (left instanceof AVLNodeEmpty<T> && right instanceof AVLNodeEmpty<T>)
			return value.toString();
		else
			return "%s -> (%s, %s)".formatted(value.toString(), left.toString(), right.toString());
	}

	public AVLNodeFilled<T> insert(T element) {

		if (comparator.compare(value, element) < 0) {
			AVLNode<T> newRight = right.insert(element);
			AVLNodeFilled<T> node = new AVLNodeFilled<>(comparator, value, left, newRight);

			int bf = node.left.height() - node.right.height();
			if (bf < -1) {
				AVLNodeFilled<T> R = (AVLNodeFilled<T>) node.right;

				if (R.left.height() > R.right.height()) {
					AVLNodeFilled<T> newRight2 = R.rightRotate();
					node = new AVLNodeFilled<>(comparator, node.value, node.left, newRight2);
				}

				return node.leftRotate();
			}
			return node;

		} else if (comparator.compare(element, value) < 0) {

			AVLNode<T> newLeft = left.insert(element);
			AVLNodeFilled<T> node = new AVLNodeFilled<>(comparator, value, newLeft, right);


			int bf = node.left.height() - node.right.height();
			if (bf > 1) {
				AVLNodeFilled<T> L = (AVLNodeFilled<T>) node.left;

				if (L.right.height() > L.left.height()) {
					AVLNodeFilled<T> newLeft2 = L.leftRotate();
					node = new AVLNodeFilled<>(comparator, node.value, newLeft2, node.right);
				}

				return node.rightRotate();
			}
			return node;

		} else {

			return this;
		}
	}

	/**
	 * Executes a left rotation on the current node, as defined
	 * by the AVL Tree algorithm.
	 * @return the new node taking this node's place after rotation
	 */
	private AVLNodeFilled<T> leftRotate() {
		AVLNodeFilled<T> y = (AVLNodeFilled<T>) right;
		AVLNode<T> yL = y.left;

		AVLNodeFilled<T> newLeft = new AVLNodeFilled<>(comparator, this.value, this.left, yL);
		return new AVLNodeFilled<>(comparator, y.value, newLeft, y.right);
	}


	/**
	 * Executes a right rotation on the current node, as defined
	 * by the AVL Tree algorithm.
	 * @return the new node taking this node's place after rotation
	 */
	private AVLNodeFilled<T> rightRotate() {
		AVLNodeFilled<T> y = (AVLNodeFilled<T>) left;
		AVLNode<T> yR = y.right;

		AVLNodeFilled<T> newRight = new AVLNodeFilled<>(comparator, this.value, yR, this.right);
		return new AVLNodeFilled<>(comparator, y.value, y.left, newRight);
	}

	public T getAtIndex(int i) {
		if (i < left.size()) return left.getAtIndex(i);
		else if (i == left.size()) return value;
		return right.getAtIndex(i - left.size() - 1);
	}

	public boolean contains(T element) {
		if (comparator.compare(value, element) < 0) {
			return right.contains(element);
		} else if (comparator.compare(element, value) < 0) {
			return left.contains(element);
		}
		return true;
	}

	public T get(T element) {
		if (comparator.compare(value, element) < 0) {
			return right.get(element);
		} else if (comparator.compare(element, value) < 0) {
			return left.get(element);
		}
		return value;
	}
}
