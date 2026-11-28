package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lq/RFQ3AA8;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "MY3jR", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final MY3jR Companion = new MY3jR(null);
    private static final String LIBRARY_NAME = "fire-sessions";
    private static final p489q.GMtmhHQ backgroundDispatcher;
    private static final p489q.GMtmhHQ blockingDispatcher;
    private static final p489q.GMtmhHQ firebaseApp;
    private static final p489q.GMtmhHQ firebaseInstallationsApi;
    private static final p489q.GMtmhHQ sessionLifecycleServiceBinder;
    private static final p489q.GMtmhHQ sessionsSettings;
    private static final p489q.GMtmhHQ transportFactory;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        p489q.GMtmhHQ gMtmhHQAXYSYCVY = p489q.GMtmhHQ.aXYSYCVY(p183g.W7Cnq5.class);
        Intrinsics.checkNotNullExpressionValue(gMtmhHQAXYSYCVY, "unqualified(FirebaseApp::class.java)");
        firebaseApp = gMtmhHQAXYSYCVY;
        p489q.GMtmhHQ gMtmhHQAXYSYCVY2 = p489q.GMtmhHQ.aXYSYCVY(R.GU39Hcg.class);
        Intrinsics.checkNotNullExpressionValue(gMtmhHQAXYSYCVY2, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = gMtmhHQAXYSYCVY2;
        p489q.GMtmhHQ gMtmhHQEszJ2B0a = p489q.GMtmhHQ.eszJ2B0a(p368m.MY3jR.class, kotlinx.coroutines.UjGBKKw.class);
        Intrinsics.checkNotNullExpressionValue(gMtmhHQEszJ2B0a, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = gMtmhHQEszJ2B0a;
        p489q.GMtmhHQ gMtmhHQEszJ2B0a2 = p489q.GMtmhHQ.eszJ2B0a(p368m.AAnYcst.class, kotlinx.coroutines.UjGBKKw.class);
        Intrinsics.checkNotNullExpressionValue(gMtmhHQEszJ2B0a2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = gMtmhHQEszJ2B0a2;
        p489q.GMtmhHQ gMtmhHQAXYSYCVY3 = p489q.GMtmhHQ.aXYSYCVY(qszy7qz.JQAVH.class);
        Intrinsics.checkNotNullExpressionValue(gMtmhHQAXYSYCVY3, "unqualified(TransportFactory::class.java)");
        transportFactory = gMtmhHQAXYSYCVY3;
        p489q.GMtmhHQ gMtmhHQAXYSYCVY4 = p489q.GMtmhHQ.aXYSYCVY(com.google.firebase.sessions.settings.XbU7b.class);
        Intrinsics.checkNotNullExpressionValue(gMtmhHQAXYSYCVY4, "unqualified(SessionsSettings::class.java)");
        sessionsSettings = gMtmhHQAXYSYCVY4;
        p489q.GMtmhHQ gMtmhHQAXYSYCVY5 = p489q.GMtmhHQ.aXYSYCVY(AfGFIA.class);
        Intrinsics.checkNotNullExpressionValue(gMtmhHQAXYSYCVY5, "unqualified(SessionLifec…erviceBinder::class.java)");
        sessionLifecycleServiceBinder = gMtmhHQAXYSYCVY5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Lx1jI getComponents$lambda$0(p489q.LNd998w lNd998w) {
        Object objIvfTYNl = lNd998w.ivfTYNl(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl, "container[firebaseApp]");
        Object objIvfTYNl2 = lNd998w.ivfTYNl(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl2, "container[sessionsSettings]");
        Object objIvfTYNl3 = lNd998w.ivfTYNl(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl3, "container[backgroundDispatcher]");
        Object objIvfTYNl4 = lNd998w.ivfTYNl(sessionLifecycleServiceBinder);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl4, "container[sessionLifecycleServiceBinder]");
        return new Lx1jI((p183g.W7Cnq5) objIvfTYNl, (com.google.firebase.sessions.settings.XbU7b) objIvfTYNl2, (CoroutineContext) objIvfTYNl3, (AfGFIA) objIvfTYNl4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GMtmhHQ getComponents$lambda$1(p489q.LNd998w lNd998w) {
        return new GMtmhHQ(QChIE25g.eszJ2B0a, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.firebase.sessions.settings.XbU7b getComponents$lambda$3(p489q.LNd998w lNd998w) {
        Object objIvfTYNl = lNd998w.ivfTYNl(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl, "container[firebaseApp]");
        Object objIvfTYNl2 = lNd998w.ivfTYNl(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl2, "container[blockingDispatcher]");
        Object objIvfTYNl3 = lNd998w.ivfTYNl(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl3, "container[backgroundDispatcher]");
        Object objIvfTYNl4 = lNd998w.ivfTYNl(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl4, "container[firebaseInstallationsApi]");
        return new com.google.firebase.sessions.settings.XbU7b((p183g.W7Cnq5) objIvfTYNl, (CoroutineContext) objIvfTYNl2, (CoroutineContext) objIvfTYNl3, (R.GU39Hcg) objIvfTYNl4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H8UuVVi getComponents$lambda$4(p489q.LNd998w lNd998w) {
        Context contextQ1ORKN = ((p183g.W7Cnq5) lNd998w.ivfTYNl(firebaseApp)).q1ORKN();
        Intrinsics.checkNotNullExpressionValue(contextQ1ORKN, "container[firebaseApp].applicationContext");
        Object objIvfTYNl = lNd998w.ivfTYNl(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl, "container[backgroundDispatcher]");
        return new LksRT6(contextQ1ORKN, (CoroutineContext) objIvfTYNl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AfGFIA getComponents$lambda$5(p489q.LNd998w lNd998w) {
        Object objIvfTYNl = lNd998w.ivfTYNl(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl, "container[firebaseApp]");
        return new RNKsLmd((p183g.W7Cnq5) objIvfTYNl);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p489q.RFQ3AA8> getComponents() {
        q.RFQ3AA8.AAnYcst aAnYcstOZ7qYn = p489q.RFQ3AA8.eLbhX59K(Lx1jI.class).oZ7qYn(LIBRARY_NAME);
        p489q.GMtmhHQ gMtmhHQ = firebaseApp;
        q.RFQ3AA8.AAnYcst aAnYcstAXYSYCVY = aAnYcstOZ7qYn.aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ));
        p489q.GMtmhHQ gMtmhHQ2 = sessionsSettings;
        q.RFQ3AA8.AAnYcst aAnYcstAXYSYCVY2 = aAnYcstAXYSYCVY.aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ2));
        p489q.GMtmhHQ gMtmhHQ3 = backgroundDispatcher;
        p489q.RFQ3AA8 rfq3aa8ZDWsfFRp = aAnYcstAXYSYCVY2.aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ3)).aXYSYCVY(p489q.Gyx10a.q1ORKN(sessionLifecycleServiceBinder)).osx7Pl0E(new p489q.W7Cnq5() { // from class: com.google.firebase.sessions.VVpVRy
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(lNd998w);
            }
        }).ivfTYNl().zDWsfFRp();
        p489q.RFQ3AA8 rfq3aa8ZDWsfFRp2 = p489q.RFQ3AA8.eLbhX59K(GMtmhHQ.class).oZ7qYn("session-generator").osx7Pl0E(new p489q.W7Cnq5() { // from class: com.google.firebase.sessions.SFMiYa
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(lNd998w);
            }
        }).zDWsfFRp();
        q.RFQ3AA8.AAnYcst aAnYcstAXYSYCVY3 = p489q.RFQ3AA8.eLbhX59K(AliKj1I.class).oZ7qYn("session-publisher").aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ));
        p489q.GMtmhHQ gMtmhHQ4 = firebaseInstallationsApi;
        return CollectionsKt.listOf((Object[]) new p489q.RFQ3AA8[]{rfq3aa8ZDWsfFRp, rfq3aa8ZDWsfFRp2, aAnYcstAXYSYCVY3.aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ4)).aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ2)).aXYSYCVY(p489q.Gyx10a.uYRSwDm(transportFactory)).aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ3)).osx7Pl0E(new p489q.W7Cnq5() { // from class: com.google.firebase.sessions.U080F
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebaseSessionsRegistrar.getComponents$lambda$2(lNd998w);
            }
        }).zDWsfFRp(), p489q.RFQ3AA8.eLbhX59K(com.google.firebase.sessions.settings.XbU7b.class).oZ7qYn("sessions-settings").aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ)).aXYSYCVY(p489q.Gyx10a.q1ORKN(blockingDispatcher)).aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ3)).aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ4)).osx7Pl0E(new p489q.W7Cnq5() { // from class: com.google.firebase.sessions.VI3TfJlk
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebaseSessionsRegistrar.getComponents$lambda$3(lNd998w);
            }
        }).zDWsfFRp(), p489q.RFQ3AA8.eLbhX59K(H8UuVVi.class).oZ7qYn("sessions-datastore").aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ)).aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ3)).osx7Pl0E(new p489q.W7Cnq5() { // from class: com.google.firebase.sessions.Gyx10a
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebaseSessionsRegistrar.getComponents$lambda$4(lNd998w);
            }
        }).zDWsfFRp(), p489q.RFQ3AA8.eLbhX59K(AfGFIA.class).oZ7qYn("sessions-service-binder").aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQ)).osx7Pl0E(new p489q.W7Cnq5() { // from class: com.google.firebase.sessions.NUIvmoc
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebaseSessionsRegistrar.getComponents$lambda$5(lNd998w);
            }
        }).zDWsfFRp(), p338l0.GU39Hcg.aXYSYCVY(LIBRARY_NAME, "2.0.5")});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AliKj1I getComponents$lambda$2(p489q.LNd998w lNd998w) {
        Object objIvfTYNl = lNd998w.ivfTYNl(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl, "container[firebaseApp]");
        Object objIvfTYNl2 = lNd998w.ivfTYNl(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl2, "container[firebaseInstallationsApi]");
        Object objIvfTYNl3 = lNd998w.ivfTYNl(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl3, "container[sessionsSettings]");
        Q.AAnYcst aAnYcstOZ7qYn = lNd998w.oZ7qYn(transportFactory);
        Intrinsics.checkNotNullExpressionValue(aAnYcstOZ7qYn, jGfEYZZVjlBl.qArHFjWdgR);
        W7Cnq5 w7Cnq5 = new W7Cnq5(aAnYcstOZ7qYn);
        Object objIvfTYNl4 = lNd998w.ivfTYNl(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objIvfTYNl4, "container[backgroundDispatcher]");
        return new ItX6BnZf((p183g.W7Cnq5) objIvfTYNl, (R.GU39Hcg) objIvfTYNl2, (com.google.firebase.sessions.settings.XbU7b) objIvfTYNl3, w7Cnq5, (CoroutineContext) objIvfTYNl4);
    }
}
