package com.paytm.sprint.sdk.analytics;

import Cb.B7egvu;
import Cb.FjjWA4N;
import Cb.Q5YIo;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u000f\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u000e !\"#$%&'()*+,-¨\u0006."}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "", "<init>", "()V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self", "(Lcom/paytm/sprint/sdk/analytics/InteractionInfo;LBb/LNd998w;LAb/XbU7b;)V", "Companion", "Click", "Change", "Focus", "Blur", "Toggle", "Appear", "Disappear", "Load", "Scroll", "Swipe", "LongPress", "ItemClick", "Submit", "Reset", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Appear;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Blur;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Change;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Click;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Disappear;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Focus;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Load;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$LongPress;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Reset;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Scroll;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Submit;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Swipe;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class InteractionInfo {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InteractionInfo._init_$_anonymous_();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Appear;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Appear extends InteractionInfo {
        public static final int $stable = 0;
        public static final Appear INSTANCE = new Appear();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.Appear._init_$_anonymous_();
            }
        });

        private Appear() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu("appear", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Blur;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Blur extends InteractionInfo {
        public static final int $stable = 0;
        public static final Blur INSTANCE = new Blur();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.Blur._init_$_anonymous_();
            }
        });

        private Blur() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu("blur", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0018J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010&\u0012\u0004\b(\u0010%\u001a\u0004\b'\u0010\u0018¨\u0006+"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Change;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "", "value", "", "characterCount", "<init>", "(Ljava/lang/String;I)V", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;ILCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Change;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Change;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getValue", "getValue$annotations", "()V", "I", "getCharacterCount", "getCharacterCount$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Change extends InteractionInfo {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int characterCount;
        private final String value;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Change$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Change;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return InteractionInfo$Change$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Change(int i10, String str, int i11, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, InteractionInfo$Change$$serializer.INSTANCE.getDescriptor());
            }
            this.value = str;
            this.characterCount = i11;
        }

        public static /* synthetic */ Change copy$default(Change change, String str, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = change.value;
            }
            if ((i11 & 2) != 0) {
                i10 = change.characterCount;
            }
            return change.copy(str, i10);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Change self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            InteractionInfo.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.value);
            output.eTQUrp(serialDesc, 1, self.characterCount);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCharacterCount() {
            return this.characterCount;
        }

        public final Change copy(String value, int characterCount) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Change(value, characterCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Change)) {
                return false;
            }
            Change change = (Change) other;
            return Intrinsics.areEqual(this.value, change.value) && this.characterCount == change.characterCount;
        }

        public final int getCharacterCount() {
            return this.characterCount;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.value.hashCode() * 31) + Integer.hashCode(this.characterCount);
        }

        public String toString() {
            return "Change(value=" + this.value + ", characterCount=" + this.characterCount + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Change(String value, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.characterCount = i10;
        }

        public static /* synthetic */ void getCharacterCount$annotations() {
        }

        public static /* synthetic */ void getValue$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Click;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Click extends InteractionInfo {
        public static final int $stable = 0;
        public static final Click INSTANCE = new Click();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.Click._init_$_anonymous_();
            }
        });

        private Click() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu(SFConstants.CLICK, INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return (p739yb.AAnYcst) InteractionInfo.$cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Disappear;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Disappear extends InteractionInfo {
        public static final int $stable = 0;
        public static final Disappear INSTANCE = new Disappear();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.Disappear._init_$_anonymous_();
            }
        });

        private Disappear() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu("disappear", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Focus;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Focus extends InteractionInfo {
        public static final int $stable = 0;
        public static final Focus INSTANCE = new Focus();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.Focus._init_$_anonymous_();
            }
        });

        private Focus() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu("focus", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0016R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u0018¨\u0006-"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "", "itemIndex", "Lkotlinx/serialization/json/JsonElement;", TooltipItemAddressModel.TYPE_ITEM, "<init>", "(ILkotlinx/serialization/json/JsonElement;)V", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(IILkotlinx/serialization/json/JsonElement;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()I", "component2", "()Lkotlinx/serialization/json/JsonElement;", "copy", "(ILkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getItemIndex", "getItemIndex$annotations", "()V", "Lkotlinx/serialization/json/JsonElement;", "getItem", "getItem$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ItemClick extends InteractionInfo {
        private final JsonElement item;
        private final int itemIndex;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$ItemClick;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return InteractionInfo$ItemClick$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ItemClick(int i10, int i11, JsonElement jsonElement, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, InteractionInfo$ItemClick$$serializer.INSTANCE.getDescriptor());
            }
            this.itemIndex = i11;
            this.item = jsonElement;
        }

        public static /* synthetic */ ItemClick copy$default(ItemClick itemClick, int i10, JsonElement jsonElement, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = itemClick.itemIndex;
            }
            if ((i11 & 2) != 0) {
                jsonElement = itemClick.item;
            }
            return itemClick.copy(i10, jsonElement);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(ItemClick self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            InteractionInfo.write$Self(self, output, serialDesc);
            output.eTQUrp(serialDesc, 0, self.itemIndex);
            output.wtGiK9b(serialDesc, 1, Db.Gyx10a.eszJ2B0a, self.item);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getItemIndex() {
            return this.itemIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonElement getItem() {
            return this.item;
        }

        public final ItemClick copy(int itemIndex, JsonElement item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new ItemClick(itemIndex, item);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemClick)) {
                return false;
            }
            ItemClick itemClick = (ItemClick) other;
            return this.itemIndex == itemClick.itemIndex && Intrinsics.areEqual(this.item, itemClick.item);
        }

        public final JsonElement getItem() {
            return this.item;
        }

        public final int getItemIndex() {
            return this.itemIndex;
        }

        public int hashCode() {
            return (Integer.hashCode(this.itemIndex) * 31) + this.item.hashCode();
        }

        public String toString() {
            return "ItemClick(itemIndex=" + this.itemIndex + ", item=" + this.item + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemClick(int i10, JsonElement item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.itemIndex = i10;
            this.item = item;
        }

        public static /* synthetic */ void getItem$annotations() {
        }

        public static /* synthetic */ void getItemIndex$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Load;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Load extends InteractionInfo {
        public static final int $stable = 0;
        public static final Load INSTANCE = new Load();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.Load._init_$_anonymous_();
            }
        });

        private Load() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu("load", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$LongPress;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LongPress extends InteractionInfo {
        public static final int $stable = 0;
        public static final LongPress INSTANCE = new LongPress();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.LongPress._init_$_anonymous_();
            }
        });

        private LongPress() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu("longPress", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Reset;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Reset extends InteractionInfo {
        public static final int $stable = 0;
        public static final Reset INSTANCE = new Reset();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.Reset._init_$_anonymous_();
            }
        });

        private Reset() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu(AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0015R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b'\u0010%\u001a\u0004\b&\u0010\u0015¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Scroll;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "", "scrollPosition", "scrollDelta", "<init>", "(II)V", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(IIILCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Scroll;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()I", "component2", "copy", "(II)Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Scroll;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getScrollPosition", "getScrollPosition$annotations", "()V", "getScrollDelta", "getScrollDelta$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Scroll extends InteractionInfo {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int scrollDelta;
        private final int scrollPosition;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Scroll$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Scroll;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return InteractionInfo$Scroll$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Scroll(int i10, int i11, int i12, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, InteractionInfo$Scroll$$serializer.INSTANCE.getDescriptor());
            }
            this.scrollPosition = i11;
            this.scrollDelta = i12;
        }

        public static /* synthetic */ Scroll copy$default(Scroll scroll, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = scroll.scrollPosition;
            }
            if ((i12 & 2) != 0) {
                i11 = scroll.scrollDelta;
            }
            return scroll.copy(i10, i11);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Scroll self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            InteractionInfo.write$Self(self, output, serialDesc);
            output.eTQUrp(serialDesc, 0, self.scrollPosition);
            output.eTQUrp(serialDesc, 1, self.scrollDelta);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getScrollPosition() {
            return this.scrollPosition;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getScrollDelta() {
            return this.scrollDelta;
        }

        public final Scroll copy(int scrollPosition, int scrollDelta) {
            return new Scroll(scrollPosition, scrollDelta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scroll)) {
                return false;
            }
            Scroll scroll = (Scroll) other;
            return this.scrollPosition == scroll.scrollPosition && this.scrollDelta == scroll.scrollDelta;
        }

        public final int getScrollDelta() {
            return this.scrollDelta;
        }

        public final int getScrollPosition() {
            return this.scrollPosition;
        }

        public int hashCode() {
            return (Integer.hashCode(this.scrollPosition) * 31) + Integer.hashCode(this.scrollDelta);
        }

        public String toString() {
            return "Scroll(scrollPosition=" + this.scrollPosition + ", scrollDelta=" + this.scrollDelta + ")";
        }

        public Scroll(int i10, int i11) {
            super(null);
            this.scrollPosition = i10;
            this.scrollDelta = i11;
        }

        public static /* synthetic */ void getScrollDelta$annotations() {
        }

        public static /* synthetic */ void getScrollPosition$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Submit;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "<init>", "()V", "Lyb/AAnYcst;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Submit extends InteractionInfo {
        public static final int $stable = 0;
        public static final Submit INSTANCE = new Submit();
        private static final /* synthetic */ Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.analytics.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InteractionInfo.Submit._init_$_anonymous_();
            }
        });

        private Submit() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
            return new B7egvu(DirectFormItemType.SUBMIT, INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u0019¨\u0006-"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Swipe;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "", "direction", "", "distance", "<init>", "(Ljava/lang/String;F)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;FLCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Swipe;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()F", "copy", "(Ljava/lang/String;F)Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Swipe;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDirection", "getDirection$annotations", "()V", "F", "getDistance", "getDistance$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Swipe extends InteractionInfo {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String direction;
        private final float distance;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Swipe$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Swipe;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return InteractionInfo$Swipe$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Swipe(int i10, String str, float f10, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, InteractionInfo$Swipe$$serializer.INSTANCE.getDescriptor());
            }
            this.direction = str;
            this.distance = f10;
        }

        public static /* synthetic */ Swipe copy$default(Swipe swipe, String str, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = swipe.direction;
            }
            if ((i10 & 2) != 0) {
                f10 = swipe.distance;
            }
            return swipe.copy(str, f10);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Swipe self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            InteractionInfo.write$Self(self, output, serialDesc);
            output.c1pvtY(serialDesc, 0, self.direction);
            output.zPJpxWz(serialDesc, 1, self.distance);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDirection() {
            return this.direction;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getDistance() {
            return this.distance;
        }

        public final Swipe copy(String direction, float distance) {
            Intrinsics.checkNotNullParameter(direction, "direction");
            return new Swipe(direction, distance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Swipe)) {
                return false;
            }
            Swipe swipe = (Swipe) other;
            return Intrinsics.areEqual(this.direction, swipe.direction) && Float.compare(this.distance, swipe.distance) == 0;
        }

        public final String getDirection() {
            return this.direction;
        }

        public final float getDistance() {
            return this.distance;
        }

        public int hashCode() {
            return (this.direction.hashCode() * 31) + Float.hashCode(this.distance);
        }

        public String toString() {
            return "Swipe(direction=" + this.direction + ", distance=" + this.distance + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Swipe(String direction, float f10) {
            super(null);
            Intrinsics.checkNotNullParameter(direction, "direction");
            this.direction = direction;
            this.distance = f10;
        }

        public static /* synthetic */ void getDirection$annotations() {
        }

        public static /* synthetic */ void getDistance$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @p739yb.SFMiYa
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0016R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010#\u0012\u0004\b(\u0010&\u001a\u0004\b'\u0010\u0016¨\u0006+"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "", "value", "previousValue", "<init>", "(ZZ)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(IZZLCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Z", "component2", "copy", "(ZZ)Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getValue", "getValue$annotations", "()V", "getPreviousValue", "getPreviousValue$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Toggle extends InteractionInfo {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean previousValue;
        private final boolean value;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo$Toggle;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final p739yb.AAnYcst serializer() {
                return InteractionInfo$Toggle$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Toggle(int i10, boolean z10, boolean z11, FjjWA4N fjjWA4N) {
            super(i10, fjjWA4N);
            if (3 != (i10 & 3)) {
                Q5YIo.eszJ2B0a(i10, 3, InteractionInfo$Toggle$$serializer.INSTANCE.getDescriptor());
            }
            this.value = z10;
            this.previousValue = z11;
        }

        public static /* synthetic */ Toggle copy$default(Toggle toggle, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = toggle.value;
            }
            if ((i10 & 2) != 0) {
                z11 = toggle.previousValue;
            }
            return toggle.copy(z10, z11);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$sprint_sdk_release(Toggle self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
            InteractionInfo.write$Self(self, output, serialDesc);
            output.nyeBEo(serialDesc, 0, self.value);
            output.nyeBEo(serialDesc, 1, self.previousValue);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPreviousValue() {
            return this.previousValue;
        }

        public final Toggle copy(boolean value, boolean previousValue) {
            return new Toggle(value, previousValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toggle)) {
                return false;
            }
            Toggle toggle = (Toggle) other;
            return this.value == toggle.value && this.previousValue == toggle.previousValue;
        }

        public final boolean getPreviousValue() {
            return this.previousValue;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.value) * 31) + Boolean.hashCode(this.previousValue);
        }

        public String toString() {
            return "Toggle(value=" + this.value + ", previousValue=" + this.previousValue + ")";
        }

        public Toggle(boolean z10, boolean z11) {
            super(null);
            this.value = z10;
            this.previousValue = z11;
        }

        public static /* synthetic */ void getPreviousValue$annotations() {
        }

        public static /* synthetic */ void getValue$annotations() {
        }
    }

    public /* synthetic */ InteractionInfo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
        return new p739yb.Bv3FS("com.paytm.sprint.sdk.analytics.InteractionInfo", Reflection.getOrCreateKotlinClass(InteractionInfo.class), new KClass[]{Reflection.getOrCreateKotlinClass(Appear.class), Reflection.getOrCreateKotlinClass(Blur.class), Reflection.getOrCreateKotlinClass(Change.class), Reflection.getOrCreateKotlinClass(Click.class), Reflection.getOrCreateKotlinClass(Disappear.class), Reflection.getOrCreateKotlinClass(Focus.class), Reflection.getOrCreateKotlinClass(ItemClick.class), Reflection.getOrCreateKotlinClass(Load.class), Reflection.getOrCreateKotlinClass(LongPress.class), Reflection.getOrCreateKotlinClass(Reset.class), Reflection.getOrCreateKotlinClass(Scroll.class), Reflection.getOrCreateKotlinClass(Submit.class), Reflection.getOrCreateKotlinClass(Swipe.class), Reflection.getOrCreateKotlinClass(Toggle.class)}, new p739yb.AAnYcst[]{new B7egvu("appear", Appear.INSTANCE, new Annotation[0]), new B7egvu("blur", Blur.INSTANCE, new Annotation[0]), InteractionInfo$Change$$serializer.INSTANCE, new B7egvu(SFConstants.CLICK, Click.INSTANCE, new Annotation[0]), new B7egvu("disappear", Disappear.INSTANCE, new Annotation[0]), new B7egvu("focus", Focus.INSTANCE, new Annotation[0]), InteractionInfo$ItemClick$$serializer.INSTANCE, new B7egvu("load", Load.INSTANCE, new Annotation[0]), new B7egvu("longPress", LongPress.INSTANCE, new Annotation[0]), new B7egvu(AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, Reset.INSTANCE, new Annotation[0]), InteractionInfo$Scroll$$serializer.INSTANCE, new B7egvu(DirectFormItemType.SUBMIT, Submit.INSTANCE, new Annotation[0]), InteractionInfo$Swipe$$serializer.INSTANCE, InteractionInfo$Toggle$$serializer.INSTANCE}, new Annotation[0]);
    }

    private InteractionInfo() {
    }

    public /* synthetic */ InteractionInfo(int i10, FjjWA4N fjjWA4N) {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(InteractionInfo self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
    }
}
