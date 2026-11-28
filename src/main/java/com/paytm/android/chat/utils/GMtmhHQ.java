package com.paytm.android.chat.utils;

import com.paytm.android.chat.view.PayButtonView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import p217h2.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GMtmhHQ {
    public static final /* synthetic */ KProperty[] uTIfLNK0 = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(GMtmhHQ.class, "mChannel", "getMChannel()Lcom/paytm/android/chat/data/models/channels/MPCChannel;", 0))};
    public static final int uYRSwDm = 8;
    public final boolean aXYSYCVY;
    public Boolean dUI84;
    public final p217h2.N1vNRFSd eLbhX59K;
    public final boolean eszJ2B0a;
    public final Function0 ivfTYNl;
    public Boolean oZ7qYn;
    public final ReadWriteProperty osx7Pl0E;
    public ReceiverUserState q1ORKN;
    public Boolean qLLw0g;
    public Boolean rjljd6i;
    public final CWlPQz9u zDWsfFRp;
    public Boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ObservableProperty {
        public final /* synthetic */ GMtmhHQ eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Object obj, GMtmhHQ gMtmhHQ) {
            super(obj);
            this.eszJ2B0a = gMtmhHQ;
        }

        @Override // kotlin.properties.ObservableProperty
        public void afterChange(KProperty property, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.eszJ2B0a.dUI84 = null;
            this.eszJ2B0a.oZ7qYn = null;
            this.eszJ2B0a.rjljd6i = null;
        }
    }

    public GMtmhHQ(boolean z10, boolean z11, p217h2.N1vNRFSd payBlacklistConfig, CWlPQz9u selfTransferCtaConfig, Function0 showInBottomSheet) {
        Intrinsics.checkNotNullParameter(payBlacklistConfig, "payBlacklistConfig");
        Intrinsics.checkNotNullParameter(selfTransferCtaConfig, "selfTransferCtaConfig");
        Intrinsics.checkNotNullParameter(showInBottomSheet, "showInBottomSheet");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = payBlacklistConfig;
        this.zDWsfFRp = selfTransferCtaConfig;
        this.ivfTYNl = showInBottomSheet;
        Delegates delegates = Delegates.INSTANCE;
        this.osx7Pl0E = new MY3jR(null, this);
    }

    public final boolean dUI84() {
        Boolean bool = this.zPJpxWz;
        if (bool != null) {
            return bool.booleanValue();
        }
        p672w2.U080F u080fZDWsfFRp = zDWsfFRp();
        if (u080fZDWsfFRp == null || u080fZDWsfFRp.gGesuy64() || u080fZDWsfFRp.supclA() != PayButtonView.Type.EBD_BUTTON) {
            return false;
        }
        this.zPJpxWz = Boolean.TRUE;
        return true;
    }

    public final boolean ivfTYNl(p672w2.U080F u080f) {
        List<String> regexList;
        String strEszJ2B0a;
        if (Intrinsics.areEqual(this.eLbhX59K.getEnabled(), Boolean.FALSE)) {
            return true;
        }
        if (u080f.fIz14cTt() == null) {
            return false;
        }
        if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{ChannelCustomType.Types.P2C.VPA, ChannelCustomType.Types.P2C.VPAM}), u080f.fIz14cTt()) && (regexList = this.eLbhX59K.getRegexList()) != null) {
            for (String str : regexList) {
                G2.VI3TfJlk vI3TfJlkGbFHS2 = u080f.gbFHS2();
                if (vI3TfJlkGbFHS2 != null && (strEszJ2B0a = vI3TfJlkGbFHS2.eszJ2B0a()) != null && new Regex(str).matches(strEszJ2B0a)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean oZ7qYn() {
        Boolean bool = this.oZ7qYn;
        if (bool != null) {
            return bool.booleanValue();
        }
        p672w2.U080F u080fZDWsfFRp = zDWsfFRp();
        boolean z10 = false;
        if (u080fZDWsfFRp != null) {
            boolean zGGesuy64 = u080fZDWsfFRp.gGesuy64();
            boolean z11 = u080fZDWsfFRp.supclA() == PayButtonView.Type.PAY_BUTTON;
            if (!zGGesuy64 && z11 && !CollectionsKt.contains(CollectionsKt.listOf((Object[]) new ReceiverUserState[]{ReceiverUserState.INVITE, ReceiverUserState.DORMANT, ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER}), this.q1ORKN) && ivfTYNl(u080fZDWsfFRp)) {
                z10 = true;
            }
            this.oZ7qYn = Boolean.valueOf(z10);
        }
        return z10;
    }

    public final void osx7Pl0E(p672w2.U080F u080f) {
        this.osx7Pl0E.setValue(this, uTIfLNK0[0], u080f);
    }

    public final PayButtonView.Type q1ORKN() {
        if (qLLw0g()) {
            return PayButtonView.Type.SPLIT;
        }
        if (oZ7qYn()) {
            return PayButtonView.Type.PAY_BUTTON;
        }
        if (rjljd6i()) {
            return PayButtonView.Type.SCAN_BUTTON;
        }
        if (dUI84()) {
            return PayButtonView.Type.EBD_BUTTON;
        }
        return zPJpxWz() ? PayButtonView.Type.SELF_TRANSFER_BUTTON : PayButtonView.Type.NONE;
    }

    public final boolean qLLw0g() {
        Boolean bool = this.dUI84;
        if (bool != null) {
            return bool.booleanValue();
        }
        p672w2.U080F u080fZDWsfFRp = zDWsfFRp();
        boolean z10 = false;
        if (u080fZDWsfFRp != null) {
            if (u080fZDWsfFRp.gGesuy64() && (this.eszJ2B0a || this.aXYSYCVY)) {
                z10 = true;
            }
            this.dUI84 = Boolean.valueOf(z10);
        }
        return z10;
    }

    public final boolean rjljd6i() {
        Boolean bool = this.rjljd6i;
        if (bool != null) {
            return bool.booleanValue();
        }
        p672w2.U080F u080fZDWsfFRp = zDWsfFRp();
        boolean z10 = false;
        if (u080fZDWsfFRp != null) {
            boolean zGGesuy64 = u080fZDWsfFRp.gGesuy64();
            boolean z11 = u080fZDWsfFRp.supclA() == PayButtonView.Type.SCAN_BUTTON;
            if (!zGGesuy64 && z11) {
                z10 = true;
            }
            this.rjljd6i = Boolean.valueOf(z10);
        }
        return z10;
    }

    public final void uTIfLNK0(p672w2.U080F channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        osx7Pl0E(channel);
    }

    public final void uYRSwDm(ReceiverUserState receiverUserState) {
        this.q1ORKN = receiverUserState;
    }

    public final p672w2.U080F zDWsfFRp() {
        return (p672w2.U080F) this.osx7Pl0E.getValue(this, uTIfLNK0[0]);
    }

    public final boolean zPJpxWz() {
        Boolean bool = this.qLLw0g;
        if (bool != null) {
            return bool.booleanValue();
        }
        p672w2.U080F u080fZDWsfFRp = zDWsfFRp();
        if (u080fZDWsfFRp == null) {
            return false;
        }
        List<String> customTypes = this.zDWsfFRp.getCustomTypes();
        if ((customTypes != null && !CollectionsKt.contains(customTypes, u080fZDWsfFRp.fIz14cTt())) || u080fZDWsfFRp.supclA() != PayButtonView.Type.SELF_TRANSFER_BUTTON) {
            return false;
        }
        this.qLLw0g = Boolean.TRUE;
        return true;
    }
}
