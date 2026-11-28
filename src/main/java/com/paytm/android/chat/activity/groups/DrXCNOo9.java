package com.paytm.android.chat.activity.groups;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class DrXCNOo9 implements Serializable {
    public static final int $stable = 0;
    private final String title;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends DrXCNOo9 {
        public static final int $stable = 0;
        public static final AAnYcst INSTANCE = new AAnYcst();

        private AAnYcst() {
            super("New Chat", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends DrXCNOo9 {
        public static final int $stable = 0;
        public static final MY3jR INSTANCE = new MY3jR();

        private MY3jR() {
            super("Chat Home", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends DrXCNOo9 {
        public static final int $stable = 0;
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        private RFQ3AA8() {
            super("PaymentCard", null);
        }
    }

    public /* synthetic */ DrXCNOo9(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getTitle() {
        return this.title;
    }

    private DrXCNOo9(String str) {
        this.title = str;
    }
}
