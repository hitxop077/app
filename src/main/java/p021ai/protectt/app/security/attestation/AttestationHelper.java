package p021ai.protectt.app.security.attestation;

import Ac.RFQ3AA8;
import U9.MY3jR;
import Z9.ANa7XE;
import Z9.Ncz6mJ;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.flow.AliKj1I;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p497q7.SFMiYa;
import vu.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 i2\u00020\u0001:\u0001iB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0010J\u0010\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0004H\u0002J7\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00102\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020+04H\u0082@ø\u0001\u0000¢\u0006\u0002\u00106J\u0010\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010:\u001a\u00020+2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020+2\u0006\u0010>\u001a\u000200H\u0002J\u000e\u0010?\u001a\u00020+2\u0006\u0010@\u001a\u00020\u0004J\u0019\u0010A\u001a\u00020+2\u0006\u0010B\u001a\u00020CH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010DJ\u001d\u0010E\u001a\u00020+2\u000e\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0GH\u0002¢\u0006\u0002\u0010IJ\u0018\u0010J\u001a\u00020+2\u0006\u0010K\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u0004H\u0002J\u0012\u0010M\u001a\u00020+2\b\u0010K\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020CH\u0002J\u001d\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040G2\u0006\u0010Q\u001a\u00020RH\u0002¢\u0006\u0002\u0010SJ \u0010T\u001a\u0002002\u0006\u0010U\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0010H\u0002J \u0010V\u001a\u00020+2\u0006\u0010U\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0010H\u0002J\u0010\u0010W\u001a\u00020\u00102\u0006\u00108\u001a\u00020XH\u0002J\u0011\u0010Y\u001a\u00020+H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010ZJ\u0018\u0010[\u001a\u00020+2\u0006\u0010\\\u001a\u00020H2\u0006\u0010]\u001a\u00020CH\u0002J\u001d\u0010^\u001a\u00020+2\u000e\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0GH\u0002¢\u0006\u0002\u0010IJ\b\u0010_\u001a\u00020+H\u0002J\b\u0010`\u001a\u00020+H\u0002J\b\u0010a\u001a\u00020+H\u0002J\u0010\u0010b\u001a\u00020+2\u0006\u0010.\u001a\u00020\u0004H\u0002J\u0010\u0010c\u001a\u00020+2\u0006\u0010d\u001a\u00020\u0004H\u0002J\u001d\u0010e\u001a\u00020+2\u000e\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0GH\u0002¢\u0006\u0002\u0010IJ\u0010\u0010f\u001a\u00020+2\u0006\u0010g\u001a\u00020\u0004H\u0002J\u001d\u0010h\u001a\u00020+2\u000e\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0GH\u0002¢\u0006\u0002\u0010IR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0015\u0010\u0012R\u001b\u0010\u0017\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0018\u0010\u0012R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\"R\u001a\u0010&\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\"R\u000e\u0010)\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006j"}, d2 = {"Lai/protectt/app/security/attestation/AttestationHelper;", "", "()V", RkpDetection.RKP_TAG, "", "applicationId", "decodedCaliforniaTag", "getDecodedCaliforniaTag", "()Ljava/lang/String;", "decodedCaliforniaTag$delegate", "Lkotlin/Lazy;", "decodedChiteromanTag", "getDecodedChiteromanTag", "decodedChiteromanTag$delegate", "digests", "hasAttestKey", "", "getHasAttestKey", "()Z", "hasAttestKey$delegate", "hasDeviceIds", "getHasDeviceIds", "hasDeviceIds$delegate", "hasStrongBox", "getHasStrongBox", "hasStrongBox$delegate", "keyStore", "Ljava/security/KeyStore;", "getKeyStore", "()Ljava/security/KeyStore;", "keyStore$delegate", "preferAttestKey", "getPreferAttestKey", "setPreferAttestKey", "(Z)V", "preferIncludeProps", "getPreferIncludeProps", "setPreferIncludeProps", "preferStrongBox", "getPreferStrongBox", "setPreferStrongBox", "purpose", "LC112", "", "flag", "appendOrCreateAttestation", SFMiYa.KEY_SEATS_INFO, "attestRungWithRetries", "Lai/protectt/app/security/attestation/AttestationResult;", "useStrongBox", "includeProps", "onError", "Lkotlin/Function1;", "Lai/protectt/app/security/attestation/AttestationException;", "(ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attestationFailureReason", "e", "", "attestationId", "attestation", "Lai/protectt/app/security/attestation/Attestation;", "attestationSuccess", "success", "authBootState", "state", "backoff", "attempt", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bootBypassDetection", "certs", "", "Ljava/security/cert/X509Certificate;", "([Ljava/security/cert/X509Certificate;)V", "checkIssuerParts", "newKey", "issuer", "checkKnownIssuer", "codeName", "code", "createAuthorizationItems", "list", "Lai/protectt/app/security/attestation/AuthorizationList;", "(Lai/protectt/app/security/attestation/AuthorizationList;)[Ljava/lang/String;", "doAttestation", "alias", "generateKey", "isTransient", "Ljava/security/ProviderException;", "performAttestation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processCertificate", "cert", "index", "processCertificates", "publishAttestationUnavailable", "publishCertificateSerials", "publishChainSerials", "setAttestation", "setBootLevel", "level", "setCurrentIssuer", "updateAsopCertificate", "issuerDn", "updateChainSerials", "Companion", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AttestationHelper {
    private static final long BACKOFF_BASE_MS = 200;
    private static final int MAX_CAUSE_CHAIN_DEPTH = 8;
    private static final int MAX_TRANSIENT_RETRIES = 2;
    private static volatile AttestationHelper instance;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> bypassCheck = new CopyOnWriteArrayList();
    private static final List<String> chainSerials = new CopyOnWriteArrayList();
    private static final List<String> chainSerialsWithIndex = new CopyOnWriteArrayList();
    private static volatile String asopCert = "";
    private static final Map<String, String> resultBuilder = new ConcurrentHashMap();
    private static volatile String currentX509CertIssuer = "";
    private static volatile String certificateException = "";
    private static final List<X509Certificate> certChain = new CopyOnWriteArrayList();
    private final String TAG = "AttestationHelper";

    /* JADX INFO: renamed from: hasStrongBox$delegate, reason: from kotlin metadata */
    private final Lazy hasStrongBox = LazyKt.lazy(new Function0<Boolean>() { // from class: ai.protectt.app.security.attestation.AttestationHelper$hasStrongBox$2
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            if (Build.VERSION.SDK_INT >= 28) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                if (NVYHbAY.yDLVZ().getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    });
    private boolean preferStrongBox = true;

    /* JADX INFO: renamed from: hasAttestKey$delegate, reason: from kotlin metadata */
    private final Lazy hasAttestKey = LazyKt.lazy(new Function0<Boolean>() { // from class: ai.protectt.app.security.attestation.AttestationHelper$hasAttestKey$2
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            if (Build.VERSION.SDK_INT >= 31) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                if (NVYHbAY.yDLVZ().getPackageManager().hasSystemFeature("android.hardware.keystore.app_attest_key")) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    });
    private boolean preferAttestKey = true;

    /* JADX INFO: renamed from: hasDeviceIds$delegate, reason: from kotlin metadata */
    private final Lazy hasDeviceIds = LazyKt.lazy(new Function0<Boolean>() { // from class: ai.protectt.app.security.attestation.AttestationHelper$hasDeviceIds$2
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            if (Build.VERSION.SDK_INT >= 31) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                if (NVYHbAY.yDLVZ().getPackageManager().hasSystemFeature("android.software.device_id_attestation")) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    });
    private boolean preferIncludeProps = true;
    private String purpose = "";
    private String digests = "";
    private String applicationId = "";

    /* JADX INFO: renamed from: decodedCaliforniaTag$delegate, reason: from kotlin metadata */
    private final Lazy decodedCaliforniaTag = LazyKt.lazy(new Function0<String>() { // from class: ai.protectt.app.security.attestation.AttestationHelper$decodedCaliforniaTag$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return NativeInteractor.INSTANCE.ps(20);
        }
    });

    /* JADX INFO: renamed from: decodedChiteromanTag$delegate, reason: from kotlin metadata */
    private final Lazy decodedChiteromanTag = LazyKt.lazy(new Function0<String>() { // from class: ai.protectt.app.security.attestation.AttestationHelper$decodedChiteromanTag$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return NativeInteractor.INSTANCE.ps(21);
        }
    });

    /* JADX INFO: renamed from: keyStore$delegate, reason: from kotlin metadata */
    private final Lazy keyStore = LazyKt.lazy(new Function0<KeyStore>() { // from class: ai.protectt.app.security.attestation.AttestationHelper$keyStore$2
        @Override // kotlin.jvm.functions.Function0
        public final KeyStore invoke() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore;
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020+J\u0006\u0010%\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\rR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\u001c\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\rR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lai/protectt/app/security/attestation/AttestationHelper$Companion;", "", "()V", "BACKOFF_BASE_MS", "", "MAX_CAUSE_CHAIN_DEPTH", "", "MAX_TRANSIENT_RETRIES", "asopCert", "", "getAsopCert", "()Ljava/lang/String;", "setAsopCert", "(Ljava/lang/String;)V", "bypassCheck", "", "getBypassCheck", "()Ljava/util/List;", "certChain", "Ljava/security/cert/X509Certificate;", "getCertChain", "certificateException", "getCertificateException", "setCertificateException", "chainSerials", "getChainSerials", "chainSerialsWithIndex", "getChainSerialsWithIndex", "currentX509CertIssuer", "getCurrentX509CertIssuer", "setCurrentX509CertIssuer", "instance", "Lai/protectt/app/security/attestation/AttestationHelper;", "getInstance", "()Lai/protectt/app/security/attestation/AttestationHelper;", "setInstance", "(Lai/protectt/app/security/attestation/AttestationHelper;)V", "resultBuilder", "", "encodeToBase64", "input", "", "initialize", "", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String encodeToBase64(byte[] input) {
            Intrinsics.checkNotNullParameter(input, "input");
            if (Build.VERSION.SDK_INT >= 26) {
                String strEncodeToString = Base64.getEncoder().encodeToString(input);
                Intrinsics.checkNotNull(strEncodeToString);
                return strEncodeToString;
            }
            String strEncodeToString2 = android.util.Base64.encodeToString(input, 2);
            Intrinsics.checkNotNull(strEncodeToString2);
            return strEncodeToString2;
        }

        public final String getAsopCert() {
            return AttestationHelper.asopCert;
        }

        public final List<String> getBypassCheck() {
            return AttestationHelper.bypassCheck;
        }

        public final List<X509Certificate> getCertChain() {
            return AttestationHelper.certChain;
        }

        public final String getCertificateException() {
            return AttestationHelper.certificateException;
        }

        public final List<String> getChainSerials() {
            return AttestationHelper.chainSerials;
        }

        public final List<String> getChainSerialsWithIndex() {
            return AttestationHelper.chainSerialsWithIndex;
        }

        public final String getCurrentX509CertIssuer() {
            return AttestationHelper.currentX509CertIssuer;
        }

        public final AttestationHelper getInstance() {
            return AttestationHelper.instance;
        }

        public final void initialize() {
            if (getInstance() == null) {
                synchronized (this) {
                    try {
                        Companion companion = AttestationHelper.INSTANCE;
                        if (companion.getInstance() == null) {
                            companion.setInstance(new AttestationHelper());
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public final String resultBuilder() {
            try {
                return AttestationHelper.resultBuilder.toString();
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "AttestationHelper", e10.toString(), null, 4, null);
                return getCurrentX509CertIssuer();
            }
        }

        public final void setAsopCert(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            AttestationHelper.asopCert = str;
        }

        public final void setCertificateException(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            AttestationHelper.certificateException = str;
        }

        public final void setCurrentX509CertIssuer(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            AttestationHelper.currentX509CertIssuer = str;
        }

        public final void setInstance(AttestationHelper attestationHelper) {
            AttestationHelper.instance = attestationHelper;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: ai.protectt.app.security.attestation.AttestationHelper$attestRungWithRetries$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "ai.protectt.app.security.attestation.AttestationHelper", f = "AttestationHelper.kt", i = {0, 0, 0, 0, 0, 0}, l = {502}, m = "attestRungWithRetries", n = {"this", "onError", "alias", "useStrongBox", "includeProps", "attempt"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AttestationHelper.this.attestRungWithRetries(false, false, null, this);
        }
    }

    /* JADX INFO: renamed from: ai.protectt.app.security.attestation.AttestationHelper$authBootState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "ai.protectt.app.security.attestation.AttestationHelper$authBootState$1", f = "AttestationHelper.kt", i = {}, l = {689}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24101 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24101(String str, Continuation<? super C24101> continuation) {
            super(2, continuation);
            this.$state = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24101(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = N5ObrQe.gOvlLNo;
                String str = this.$state;
                this.label = 1;
                if (aliKj1I.emit(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24101) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: ai.protectt.app.security.attestation.AttestationHelper$performAttestation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "ai.protectt.app.security.attestation.AttestationHelper", f = "AttestationHelper.kt", i = {0, 0}, l = {527}, m = "performAttestation", n = {"this", "lastError"}, s = {"L$0", "L$1"})
    public static final class C24111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24111(Continuation<? super C24111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AttestationHelper.this.performAttestation(this);
        }
    }

    private final void appendOrCreateAttestation(String info) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
        if (attestationResponse == null) {
            setAttestation(info);
            return;
        }
        attestationResponse.setAttestationResInfo(attestationResponse.getAttestationResInfo() + "|-|" + info);
        N5ObrQe.wcGR8U = attestationResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ac -> B:41:0x00c3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c0 -> B:41:0x00c3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object attestRungWithRetries(boolean r10, boolean r11, kotlin.jvm.functions.Function1<? super p021ai.protectt.app.security.attestation.AttestationException, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super p021ai.protectt.app.security.attestation.AttestationResult> r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof p021ai.protectt.app.security.attestation.AttestationHelper.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            ai.protectt.app.security.attestation.AttestationHelper$attestRungWithRetries$1 r0 = (p021ai.protectt.app.security.attestation.AttestationHelper.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ai.protectt.app.security.attestation.AttestationHelper$attestRungWithRetries$1 r0 = new ai.protectt.app.security.attestation.AttestationHelper$attestRungWithRetries$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            int r10 = r0.I$0
            boolean r11 = r0.Z$1
            boolean r12 = r0.Z$0
            java.lang.Object r2 = r0.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r5 = r0.L$0
            ai.protectt.app.security.attestation.AttestationHelper r5 = (p021ai.protectt.app.security.attestation.AttestationHelper) r5
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r12
            r12 = r11
            r11 = r13
            r13 = r4
            goto Lc3
        L40:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L48:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r2 = "Key_"
            r13.append(r2)
            r13.append(r10)
            java.lang.String r2 = "_"
            r13.append(r2)
            r13.append(r11)
            java.lang.String r13 = r13.toString()
            r2 = 0
            r5 = r11
            r11 = r10
            r10 = r2
            r2 = r13
            r13 = r12
            r12 = r5
            r5 = r9
        L6c:
            r4 = 0
            r6 = 3
            if (r10 >= r6) goto Lc7
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L7b
            ai.protectt.app.security.attestation.AttestationResult r7 = r5.doAttestation(r2, r11, r12)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r7 = kotlin.Result.m429constructorimpl(r7)     // Catch: java.lang.Throwable -> L7b
            goto L86
        L7b:
            r7 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m429constructorimpl(r7)
        L86:
            java.lang.Throwable r8 = kotlin.Result.m432exceptionOrNullimpl(r7)
            if (r8 != 0) goto L95
            boolean r10 = kotlin.Result.m435isFailureimpl(r7)
            if (r10 == 0) goto L93
            goto L94
        L93:
            r4 = r7
        L94:
            return r4
        L95:
            boolean r7 = r8 instanceof p021ai.protectt.app.security.attestation.AttestationException
            if (r7 == 0) goto Lc6
            r13.invoke(r8)
            r7 = r8
            ai.protectt.app.security.attestation.AttestationException r7 = (p021ai.protectt.app.security.attestation.AttestationException) r7
            int r7 = r7.getCode()
            if (r7 == r6) goto Lc7
            r6 = 4
            if (r7 == r6) goto Lc7
            r4 = 5
            if (r7 != r4) goto Lc5
            r4 = 2
            if (r10 >= r4) goto Lc3
            r0.L$0 = r5
            r0.L$1 = r13
            r0.L$2 = r2
            r0.Z$0 = r11
            r0.Z$1 = r12
            r0.I$0 = r10
            r0.label = r3
            java.lang.Object r4 = r5.backoff(r10, r0)
            if (r4 != r1) goto Lc3
            return r1
        Lc3:
            int r10 = r10 + r3
            goto L6c
        Lc5:
            throw r8
        Lc6:
            throw r8
        Lc7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p021ai.protectt.app.security.attestation.AttestationHelper.attestRungWithRetries(boolean, boolean, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String attestationFailureReason(Throwable e10) {
        StringBuilder sb2 = new StringBuilder();
        if (e10 instanceof AttestationException) {
            sb2.append(codeName(((AttestationException) e10).getCode()));
            sb2.append(": ");
        }
        for (int i10 = 0; e10 != null && i10 < 8; i10++) {
            if (i10 > 0) {
                sb2.append(" <- ");
            }
            try {
                sb2.append(e10.getClass().getSimpleName());
                sb2.append("='");
                sb2.append(e10.getMessage());
                sb2.append("'");
                if (Build.VERSION.SDK_INT >= 33 && N1vNRFSd.eszJ2B0a(e10)) {
                    sb2.append(" [numericErrorCode=");
                    sb2.append(XbU7b.eszJ2B0a(e10).getNumericErrorCode());
                    sb2.append(" transient=");
                    sb2.append(XbU7b.eszJ2B0a(e10).isTransientFailure());
                    sb2.append(" systemError=");
                    sb2.append(XbU7b.eszJ2B0a(e10).isSystemError());
                    sb2.append("]");
                }
            } catch (Throwable th2) {
                sb2.append("<reason-error:");
                sb2.append(th2.getClass().getSimpleName());
                sb2.append(">");
            }
            e10 = e10.getCause();
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void attestationId(Attestation attestation) {
        try {
            AuthorizationList teeEnforced = attestation.getTeeEnforced();
            Intrinsics.checkNotNullExpressionValue(teeEnforced, "getTeeEnforced(...)");
            String[] strArrCreateAuthorizationItems = createAuthorizationItems(teeEnforced);
            AuthorizationList softwareEnforced = attestation.getSoftwareEnforced();
            Intrinsics.checkNotNullExpressionValue(softwareEnforced, "getSoftwareEnforced(...)");
            String[] strArrCreateAuthorizationItems2 = createAuthorizationItems(softwareEnforced);
            String str = strArrCreateAuthorizationItems[0];
            String str2 = "";
            if (str == null && (str = strArrCreateAuthorizationItems2[0]) == null) {
                str = "";
            }
            this.purpose = str;
            String str3 = strArrCreateAuthorizationItems[1];
            if (str3 == null && (str3 = strArrCreateAuthorizationItems2[1]) == null) {
                str3 = "";
            }
            this.digests = str3;
            String str4 = strArrCreateAuthorizationItems[2];
            if (str4 == null) {
                String str5 = strArrCreateAuthorizationItems2[2];
                if (str5 != null) {
                    str2 = str5;
                }
            } else {
                str2 = str4;
            }
            this.applicationId = str2;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, this.TAG, String.valueOf(e10.getMessage()), null, 4, null);
        }
    }

    private final void attestationSuccess(AttestationResult success) {
        try {
            Attestation attestation = success.getAttestation();
            attestationId(attestation);
            AuthorizationList teeEnforced = attestation.getTeeEnforced();
            RootOfTrust rootOfTrust = teeEnforced != null ? teeEnforced.getRootOfTrust() : null;
            try {
                Map<String, String> map = resultBuilder;
                map.put("OSV", String.valueOf(AuthorizationList.getOsVersion()));
                map.put("VPL", String.valueOf(AuthorizationList.getVendorPatchLevel()));
                map.put("BPL", String.valueOf(AuthorizationList.getBootPatchLevel()));
                Companion companion = INSTANCE;
                byte[] verifiedBootKey = RootOfTrust.getVerifiedBootKey();
                Intrinsics.checkNotNullExpressionValue(verifiedBootKey, "getVerifiedBootKey(...)");
                map.put("VBK", companion.encodeToBase64(verifiedBootKey));
                byte[] verifiedBootHash = RootOfTrust.getVerifiedBootHash();
                Intrinsics.checkNotNullExpressionValue(verifiedBootHash, "getVerifiedBootHash(...)");
                map.put("VBH", companion.encodeToBase64(verifiedBootHash));
                map.put("ASL", String.valueOf(attestation.getAttestationSecurityLevel()));
                map.put("KSL", String.valueOf(attestation.getKeymasterSecurityLevel()));
                map.put("SBF", String.valueOf(getHasStrongBox()));
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, this.TAG, e10.toString(), null, 4, null);
            }
            Boolean boolValueOf = rootOfTrust != null ? Boolean.valueOf(rootOfTrust.isDeviceLocked()) : null;
            boolean z10 = rootOfTrust != null && rootOfTrust.getVerifiedBootState() == 0;
            if (boolValueOf == null) {
                appendOrCreateAttestation(NativeInteractor.INSTANCE.str304());
                authBootState("S3");
                setBootLevel("L4");
                LC112(false);
            } else if (!boolValueOf.booleanValue()) {
                setAttestation(NativeInteractor.INSTANCE.str306());
                authBootState("S2");
                setBootLevel("L3");
                LC112(false);
            } else if (z10) {
                setAttestation(NativeInteractor.INSTANCE.str305());
                authBootState("S1");
                setBootLevel("L1");
                LC112(true);
            } else {
                setAttestation(NativeInteractor.INSTANCE.str305());
                authBootState("S1");
                setBootLevel("L2");
                LC112(true);
            }
            AttestationResponse attestationResponseEszJ2B0a = U080F.eszJ2B0a();
            if (attestationResponseEszJ2B0a == null || Intrinsics.areEqual(attestationResponseEszJ2B0a.getAttestationResInfo(), NativeInteractor.INSTANCE.str305())) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                U080F.zDWsfFRp(N5ObrQe.wcGR8U);
            }
        } catch (Exception e11) {
            LogUtil.INSTANCE.error(this.TAG, "Error: " + e11, e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object backoff(int i10, Continuation<? super Unit> continuation) {
        Object objAXYSYCVY = VX4rr.aXYSYCVY(((long) (i10 + 1)) * 200, continuation);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    private final void bootBypassDetection(X509Certificate[] certs) {
        try {
            setCurrentIssuer(certs);
            processCertificates(certs);
            publishCertificateSerials();
        } catch (GeneralSecurityException e10) {
            bypassCheck.add(e10.toString());
            LogUtil.error$default(LogUtil.INSTANCE, this.TAG, "Certificate is not trusted \n" + e10, null, 4, null);
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, this.TAG, e11.toString(), null, 4, null);
        }
    }

    private final void checkIssuerParts(String newKey, String issuer) {
        if (StringsKt.contains$default((CharSequence) issuer, (CharSequence) ",", false, 2, (Object) null)) {
            for (String str : StringsKt.split$default((CharSequence) issuer, new String[]{","}, false, 0, 6, (Object) null)) {
                if (StringsKt.startsWith$default(str, "2.5.4.5=", false, 2, (Object) null)) {
                    LogUtil.INSTANCE.getClass();
                    if (StringsKt.contains$default((CharSequence) newKey, (CharSequence) str, false, 2, (Object) null)) {
                        bypassCheck.add("StartwithKnowID" + issuer);
                    }
                }
            }
        }
    }

    private final void checkKnownIssuer(String newKey) {
        String str = currentX509CertIssuer;
        LogUtil.INSTANCE.getClass();
        if (newKey != null) {
            StringsKt.contains$default((CharSequence) newKey, (CharSequence) str, false, 2, (Object) null);
        }
        if (newKey == null || newKey.length() == 0) {
            return;
        }
        if (str.length() > 0 && StringsKt.contains$default((CharSequence) newKey, (CharSequence) str, false, 2, (Object) null)) {
            bypassCheck.add("KnowID" + str);
        }
        checkIssuerParts(newKey, str);
    }

    private final String codeName(int code) {
        if (code == 0) {
            return "NOT_SUPPORT";
        }
        if (code == 1) {
            return "CERT_NOT_TRUSTED";
        }
        if (code == 2) {
            return "CANT_PARSE_RECORD";
        }
        if (code == 3) {
            return "STRONGBOX_UNAVAILABLE";
        }
        if (code == 4) {
            return "DEVICEIDS_UNAVAILABLE";
        }
        if (code == 5) {
            return "TRANSIENT";
        }
        return "UNKNOWN(" + code + ")";
    }

    private final String[] createAuthorizationItems(AuthorizationList list) {
        String string;
        Set<Integer> purposes = list.getPurposes();
        String string2 = null;
        String strPurposesToString = purposes != null ? AuthorizationList.purposesToString(purposes) : null;
        Set<Integer> digests = list.getDigests();
        String strDigestsToString = digests != null ? AuthorizationList.digestsToString(digests) : null;
        AttestationApplicationId attestationApplicationId = list.getAttestationApplicationId();
        if (attestationApplicationId != null && (string = attestationApplicationId.toString()) != null) {
            string2 = StringsKt.trim((CharSequence) string).toString();
        }
        return new String[]{strPurposesToString, strDigestsToString, string2};
    }

    private final AttestationResult doAttestation(String alias, boolean useStrongBox, boolean includeProps) throws AttestationException {
        String message;
        int i10 = 0;
        try {
            generateKey(alias, useStrongBox, includeProps);
            Certificate[] certificateChain = getKeyStore().getCertificateChain(alias);
            int length = certificateChain.length;
            X509Certificate[] x509CertificateArr = new X509Certificate[length];
            for (int i11 = 0; i11 < length; i11++) {
                Certificate certificate = certificateChain[i11];
                Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                x509CertificateArr[i11] = certificate;
            }
            certChain.addAll(ArraysKt.filterNotNull(x509CertificateArr));
            try {
                VerifyCertificateChain.verifyCertificateChain(x509CertificateArr);
                try {
                    Attestation attestation = new Attestation(x509CertificateArr[0]);
                    bootBypassDetection(x509CertificateArr);
                    return new AttestationResult(useStrongBox, attestation);
                } catch (CertificateParsingException e10) {
                    throw new AttestationException(2, e10);
                }
            } catch (GeneralSecurityException e11) {
                throw new AttestationException(1, e11);
            }
        } catch (ProviderException e12) {
            if (Build.VERSION.SDK_INT < 28 || !JQAVH.eszJ2B0a(e12)) {
                Throwable cause = e12.getCause();
                if (cause != null && (message = cause.getMessage()) != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "device ids", false, 2, (Object) null)) {
                    i10 = 4;
                } else if (isTransient(e12)) {
                    i10 = 5;
                }
            } else {
                i10 = 3;
            }
            throw new AttestationException(i10, e12);
        } catch (Exception e13) {
            throw new AttestationException(0, e13);
        }
    }

    private final void generateKey(String alias, boolean useStrongBox, boolean includeProps) throws GeneralSecurityException {
        getKeyStore().deleteEntry(alias);
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        Date date = new Date();
        String strZPJpxWz = U080F.zPJpxWz();
        KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder(alias, 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setKeyValidityStart(date).setKeyValidityForOriginationEnd(new Date(date.getTime() + ((long) 1000000))).setKeyValidityForConsumptionEnd(new Date(date.getTime() + ((long) 2000000))).setDigests("NONE", "SHA-256");
        Intrinsics.checkNotNullExpressionValue(digests, "setDigests(...)");
        if (strZPJpxWz == null || strZPJpxWz.length() == 0) {
            String string = date.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            digests.setAttestationChallenge(bytes);
        } else {
            String strAXYSYCVY = MY3jR.aXYSYCVY(strZPJpxWz);
            Intrinsics.checkNotNull(strAXYSYCVY);
            byte[] bytes2 = strAXYSYCVY.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            digests.setAttestationChallenge(bytes2);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31 && includeProps) {
            digests.setDevicePropertiesAttestationIncluded(true);
        }
        if (i10 >= 28 && useStrongBox) {
            digests.setIsStrongBoxBacked(true);
        }
        keyPairGenerator.initialize(digests.build());
        keyPairGenerator.generateKeyPair();
    }

    private final String getDecodedCaliforniaTag() {
        return (String) this.decodedCaliforniaTag.getValue();
    }

    private final String getDecodedChiteromanTag() {
        return (String) this.decodedChiteromanTag.getValue();
    }

    private final KeyStore getKeyStore() {
        Object value = this.keyStore.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (KeyStore) value;
    }

    private final boolean isTransient(ProviderException e10) {
        try {
            if (Build.VERSION.SDK_INT < 33) {
                return true;
            }
            Throwable cause = e10.getCause();
            return N1vNRFSd.eszJ2B0a(cause) && XbU7b.eszJ2B0a(cause).isTransientFailure();
        } catch (Throwable unused) {
            return false;
        }
    }

    private final void processCertificate(X509Certificate cert, int index) {
        updateAsopCertificate(cert.getIssuerDN().toString());
        String string = cert.getSerialNumber().abs().toString(16);
        String str = cert.getIssuerX500Principal().getName() + RFQ3AA8.GTM_CONSTANTS_SEPERATER + string;
        resultBuilder.put(str, cert.getNotBefore() + "|" + cert.getNotAfter());
        LogUtil.INSTANCE.getClass();
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "Generated", false, 2, (Object) null)) {
            bypassCheck.add("AUN" + str);
        }
    }

    private final void processCertificates(X509Certificate[] certs) {
        int length = certs.length;
        for (int i10 = 0; i10 < length; i10++) {
            X509Certificate x509Certificate = certs[i10];
            if (x509Certificate != null) {
                processCertificate(x509Certificate, i10);
            }
        }
        updateChainSerials(certs);
    }

    private final void publishAttestationUnavailable() {
        try {
            NativeInteractor.INSTANCE.bz39kt(new String[0]);
        } catch (Throwable th2) {
            LogUtil.error$default(LogUtil.INSTANCE, this.TAG, th2.toString(), null, 4, null);
        }
    }

    private final void publishCertificateSerials() {
        publishChainSerials();
        String string = U080F.aXYSYCVY("", "app_protectt_trik_key").toString();
        LogUtil.INSTANCE.getClass();
        checkKnownIssuer(string);
    }

    private final void publishChainSerials() {
        try {
            List<String> list = chainSerials;
            if (list.isEmpty()) {
                return;
            }
            NativeInteractor.INSTANCE.bz39kt((String[]) list.toArray(new String[0]));
        } catch (Throwable th2) {
            LogUtil.error$default(LogUtil.INSTANCE, this.TAG, th2.toString(), null, 4, null);
        }
    }

    private final void setAttestation(String info) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        N5ObrQe.wcGR8U = new AttestationResponse("ATTEST_SUCCESS", info, this.purpose, this.digests, this.applicationId);
    }

    private final void setBootLevel(String level) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intrinsics.checkNotNullParameter(level, "<set-?>");
        N5ObrQe.lQFGBD = level;
        Intrinsics.checkNotNullParameter(level, "details");
        U080F.uTIfLNK0(level, "app_protectt_Device_Info_v2");
    }

    private final void setCurrentIssuer(X509Certificate[] certs) {
        X509Certificate x509Certificate = (X509Certificate) ArraysKt.firstOrNull(certs);
        if (x509Certificate != null) {
            String name = x509Certificate.getIssuerX500Principal().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            currentX509CertIssuer = name;
        }
    }

    private final void updateAsopCertificate(String issuerDn) {
        if (asopCert.length() > 0) {
            return;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = issuerDn.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) getDecodedCaliforniaTag(), false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) getDecodedChiteromanTag(), false, 2, (Object) null)) {
            asopCert = issuerDn;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    private final void updateChainSerials(X509Certificate[] certs) {
        String str;
        BigInteger serialNumber;
        String string;
        BigInteger serialNumber2;
        BigInteger bigIntegerAbs;
        String string2;
        List<String> list = chainSerials;
        list.clear();
        ArrayList arrayList = new ArrayList();
        int length = certs.length;
        int i10 = 0;
        while (true) {
            String lowerCase = null;
            if (i10 >= length) {
                break;
            }
            X509Certificate x509Certificate = certs[i10];
            if (x509Certificate != null && (serialNumber2 = x509Certificate.getSerialNumber()) != null && (bigIntegerAbs = serialNumber2.abs()) != null && (string2 = bigIntegerAbs.toString(16)) != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = string2.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase != null) {
                arrayList.add(lowerCase);
            }
            i10++;
        }
        list.addAll(arrayList);
        List<String> list2 = chainSerialsWithIndex;
        list2.clear();
        Iterable<IndexedValue> iterableWithIndex = ArraysKt.withIndex(certs);
        ArrayList arrayList2 = new ArrayList();
        for (IndexedValue indexedValue : iterableWithIndex) {
            int index = indexedValue.getIndex();
            X509Certificate x509Certificate2 = (X509Certificate) indexedValue.component2();
            if (x509Certificate2 == null || (serialNumber = x509Certificate2.getSerialNumber()) == null || (string = serialNumber.toString(16)) == null) {
                str = null;
            } else {
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String lowerCase2 = string.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null) {
                    str = index + SFMiYa.COLON + lowerCase2;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                arrayList2.add(str);
            }
        }
        list2.addAll(arrayList2);
    }

    public final void LC112(boolean flag) {
        try {
            if (!Intrinsics.areEqual(NativeInteractor.INSTANCE.sessionVerifyV2(), "failed")) {
                if (!flag) {
                    try {
                        StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
                        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
                        if (stackTraceElement != null) {
                            stackTraceElement.getClassName();
                        }
                        if (stackTraceElement != null) {
                            stackTraceElement.getMethodName();
                        }
                        if (stackTraceElement != null) {
                            stackTraceElement.getFileName();
                        }
                        if (stackTraceElement != null) {
                            stackTraceElement.getLineNumber();
                        }
                        ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
                    } catch (Throwable unused) {
                    }
                    Ncz6mJ.gA0EO("");
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    nativeInteractor.ndkProtect(NVYHbAY.yDLVZ(), "");
                } else if (ANa7XE.f4bPf() || ANa7XE.ueK9oLv()) {
                    try {
                        StackTraceElement[] stackTrace2 = new Throwable("sx-caller-trace").getStackTrace();
                        Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
                        StackTraceElement stackTraceElement2 = (StackTraceElement) ArraysKt.firstOrNull(stackTrace2);
                        if (stackTraceElement2 != null) {
                            stackTraceElement2.getClassName();
                        }
                        if (stackTraceElement2 != null) {
                            stackTraceElement2.getMethodName();
                        }
                        if (stackTraceElement2 != null) {
                            stackTraceElement2.getFileName();
                        }
                        if (stackTraceElement2 != null) {
                            stackTraceElement2.getLineNumber();
                        }
                        ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
                    } catch (Throwable unused2) {
                    }
                    Ncz6mJ.gA0EO("");
                    NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    nativeInteractor2.ndkProtect(NVYHbAY.yDLVZ(), "");
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, this.TAG, e10.toString(), null, 4, null);
        }
    }

    public final void authBootState(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new C24101(state, null), 2, null);
    }

    public final boolean getHasAttestKey() {
        return ((Boolean) this.hasAttestKey.getValue()).booleanValue();
    }

    public final boolean getHasDeviceIds() {
        return ((Boolean) this.hasDeviceIds.getValue()).booleanValue();
    }

    public final boolean getHasStrongBox() {
        return ((Boolean) this.hasStrongBox.getValue()).booleanValue();
    }

    public final boolean getPreferAttestKey() {
        return this.preferAttestKey;
    }

    public final boolean getPreferIncludeProps() {
        return this.preferIncludeProps;
    }

    public final boolean getPreferStrongBox() {
        return this.preferStrongBox;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ab A[Catch: all -> 0x0038, CancellationException -> 0x003c, PHI: r2 r6 r7 r15
  0x00ab: PHI (r2v9 java.util.Iterator) = (r2v5 java.util.Iterator), (r2v10 java.util.Iterator) binds: [B:39:0x00a7, B:46:0x00e1] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r6v3 kotlin.jvm.internal.Ref$ObjectRef) = (r6v1 kotlin.jvm.internal.Ref$ObjectRef), (r6v4 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:39:0x00a7, B:46:0x00e1] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r7v7 ai.protectt.app.security.attestation.AttestationHelper) = 
  (r7v3 ai.protectt.app.security.attestation.AttestationHelper)
  (r7v8 ai.protectt.app.security.attestation.AttestationHelper)
 binds: [B:39:0x00a7, B:46:0x00e1] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r15v27 ai.protectt.app.security.attestation.AttestationResult) = 
  (r15v9 ai.protectt.app.security.attestation.AttestationResult)
  (r15v35 ai.protectt.app.security.attestation.AttestationResult)
 binds: [B:39:0x00a7, B:46:0x00e1] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:12:0x0033, B:45:0x00df, B:40:0x00ab, B:42:0x00b1, B:48:0x00e5, B:50:0x00eb, B:54:0x00f7, B:53:0x00f2, B:38:0x009e), top: B:63:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1 A[Catch: all -> 0x0038, CancellationException -> 0x003c, TryCatch #0 {CancellationException -> 0x003c, blocks: (B:12:0x0033, B:45:0x00df, B:40:0x00ab, B:42:0x00b1, B:48:0x00e5, B:50:0x00eb, B:54:0x00f7, B:53:0x00f2, B:38:0x009e), top: B:63:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00dc -> B:45:0x00df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object performAttestation(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p021ai.protectt.app.security.attestation.AttestationHelper.performAttestation(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setPreferAttestKey(boolean z10) {
        this.preferAttestKey = z10;
    }

    public final void setPreferIncludeProps(boolean z10) {
        this.preferIncludeProps = z10;
    }

    public final void setPreferStrongBox(boolean z10) {
        this.preferStrongBox = z10;
    }
}
