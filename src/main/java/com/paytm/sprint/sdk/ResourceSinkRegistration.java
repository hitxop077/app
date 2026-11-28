package com.paytm.sprint.sdk;

import androidx.compose.runtime.B7jyquGm;
import com.paytm.sprint.sdk.debug.ResourceTraceBuffer;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt;
import com.paytm.sprint.sdk.sdui.theme.SprintFontFamiliesKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R&\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R,\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R&\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/paytm/sprint/sdk/ResourceSinkRegistration;", "Landroidx/compose/runtime/B7jyquGm;", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer;", "buffer", "<init>", "(Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer;)V", "", "release", "()V", "onRemembered", "onForgotten", "onAbandoned", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer;", "Lkotlin/Function2;", "", "colorSink", "Lkotlin/jvm/functions/Function2;", "fontSink", "Lkotlin/Function3;", "imageSink", "Lkotlin/jvm/functions/Function3;", "lottieSink", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResourceSinkRegistration implements B7jyquGm {
    private final ResourceTraceBuffer buffer;
    private final Function2<String, String, Unit> colorSink;
    private final Function2<String, String, Unit> fontSink;
    private final Function3<String, String, String, Unit> imageSink;
    private final Function2<String, String, Unit> lottieSink;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<ResourceSinkRegistration> active = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/ResourceSinkRegistration$Companion;", "", "<init>", "()V", "active", "", "Lcom/paytm/sprint/sdk/ResourceSinkRegistration;", "applyTop", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void applyTop() {
            ResourceSinkRegistration resourceSinkRegistration = (ResourceSinkRegistration) CollectionsKt.lastOrNull(ResourceSinkRegistration.active);
            DynamicLayoutKt.setColorResolutionFailureSink(resourceSinkRegistration != null ? resourceSinkRegistration.colorSink : null);
            SprintFontFamiliesKt.setFontResolutionFailureSink(resourceSinkRegistration != null ? resourceSinkRegistration.fontSink : null);
            DynamicLayoutKt.setImageFailureSink(resourceSinkRegistration != null ? resourceSinkRegistration.imageSink : null);
            DynamicLayoutKt.setLottieFailureSink(resourceSinkRegistration != null ? resourceSinkRegistration.lottieSink : null);
        }

        private Companion() {
        }
    }

    public ResourceSinkRegistration(ResourceTraceBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.buffer = buffer;
        this.colorSink = new Function2() { // from class: com.paytm.sprint.sdk.RFQ3AA8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ResourceSinkRegistration.colorSink$lambda$0(this.njNibPNp, (String) obj, (String) obj2);
            }
        };
        this.fontSink = new Function2() { // from class: com.paytm.sprint.sdk.LNd998w
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ResourceSinkRegistration.fontSink$lambda$1(this.njNibPNp, (String) obj, (String) obj2);
            }
        };
        this.imageSink = new Function3() { // from class: com.paytm.sprint.sdk.N1vNRFSd
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ResourceSinkRegistration.imageSink$lambda$2(this.njNibPNp, (String) obj, (String) obj2, (String) obj3);
            }
        };
        this.lottieSink = new Function2() { // from class: com.paytm.sprint.sdk.XbU7b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ResourceSinkRegistration.lottieSink$lambda$3(this.njNibPNp, (String) obj, (String) obj2);
            }
        };
        active.add(this);
        INSTANCE.applyTop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit colorSink$lambda$0(ResourceSinkRegistration resourceSinkRegistration, String raw, String reason) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(reason, "reason");
        resourceSinkRegistration.buffer.addColorFailure(raw, reason, TimeUtils_androidKt.currentTimeMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fontSink$lambda$1(ResourceSinkRegistration resourceSinkRegistration, String name, String reason) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(reason, "reason");
        resourceSinkRegistration.buffer.addFontFailure(name, reason, TimeUtils_androidKt.currentTimeMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit imageSink$lambda$2(ResourceSinkRegistration resourceSinkRegistration, String url, String fallback, String reason) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Intrinsics.checkNotNullParameter(reason, "reason");
        resourceSinkRegistration.buffer.addImageFailure(url, fallback, reason, TimeUtils_androidKt.currentTimeMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lottieSink$lambda$3(ResourceSinkRegistration resourceSinkRegistration, String src, String kind) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(kind, "kind");
        resourceSinkRegistration.buffer.addLottieEntry(src, kind, TimeUtils_androidKt.currentTimeMillis());
        return Unit.INSTANCE;
    }

    private final void release() {
        if (active.remove(this)) {
            INSTANCE.applyTop();
        }
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
        release();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        release();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
    }
}
