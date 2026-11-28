package com.paytm.network;

import java.util.Stack;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class FixedSizeStack<T> extends Stack<T> {
    private int maxSize;

    public FixedSizeStack(int i10) {
        this.maxSize = i10;
    }

    @Override // java.util.Stack
    public T push(T t10) {
        if (size() >= this.maxSize) {
            pop();
        }
        return (T) super.push(t10);
    }
}
