package com.paytm.android.receivemoney.flippable;

import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public static final int osx7Pl0E = 8;
    public final Qq2TyU2J aXYSYCVY;
    public int eLbhX59K;
    public final AliKj1I eszJ2B0a;
    public EnumC1159AAnYcst ivfTYNl;
    public boolean zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.android.receivemoney.flippable.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1159AAnYcst {
        INITIAL,
        TRANSITIONING_TO_BACK,
        TRANSITIONING_TO_FRONT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC1159AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        FRONT,
        BACK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public AAnYcst() {
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 1, null, 5, null);
        this.eszJ2B0a = aliKj1IAXYSYCVY;
        this.aXYSYCVY = Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        this.ivfTYNl = EnumC1159AAnYcst.INITIAL;
    }

    public final Qq2TyU2J aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final MY3jR eLbhX59K() {
        return this.eLbhX59K % 2 == 0 ? MY3jR.FRONT : MY3jR.BACK;
    }

    public final void eszJ2B0a() {
        AliKj1I aliKj1I = this.eszJ2B0a;
        int i10 = this.zDWsfFRp ? this.eLbhX59K + 1 : this.eLbhX59K - 1;
        this.eLbhX59K = i10;
        aliKj1I.eLbhX59K(Float.valueOf(i10 * 180.0f));
    }

    public final void ivfTYNl(com.paytm.android.receivemoney.flippable.MY3jR flipAnimationType) {
        Intrinsics.checkNotNullParameter(flipAnimationType, "flipAnimationType");
        this.zDWsfFRp = CollectionsKt.listOf((Object[]) new com.paytm.android.receivemoney.flippable.MY3jR[]{com.paytm.android.receivemoney.flippable.MY3jR.VERTICAL_CLOCKWISE, com.paytm.android.receivemoney.flippable.MY3jR.HORIZONTAL_CLOCKWISE}).contains(flipAnimationType);
    }

    public final void osx7Pl0E(EnumC1159AAnYcst state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.ivfTYNl = state;
    }

    public final EnumC1159AAnYcst zDWsfFRp() {
        return this.ivfTYNl;
    }
}
