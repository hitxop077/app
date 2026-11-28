package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;
import p104db.Gyx10a;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000 <2\u00020\u0001:\n:;<=>?@ABCB\u009d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0012HÆ\u0003J\t\u0010*\u001a\u00020\u0014HÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J¡\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019¨\u0006D"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration;", "", "version", "", "dangerousPermissions", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$PermissionConfig;", "trustedInstallers", "", "blockedSignatures", "whitelistedSignatures", "riskThresholds", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$RiskThresholds;", "scanRules", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ScanRules;", "whitelistedPackages", "blockedPackages", "mdmTrustRules", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$MdmTrustRules;", "accessibilityThreatRules", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$AccessibilityThreatRules;", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$RiskThresholds;Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ScanRules;Ljava/util/Set;Ljava/util/Set;Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$MdmTrustRules;Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$AccessibilityThreatRules;)V", "getAccessibilityThreatRules", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$AccessibilityThreatRules;", "getBlockedPackages", "()Ljava/util/Set;", "getBlockedSignatures", "getDangerousPermissions", "()Ljava/util/Map;", "getMdmTrustRules", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$MdmTrustRules;", "getRiskThresholds", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$RiskThresholds;", "getScanRules", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ScanRules;", "getTrustedInstallers", "getVersion", "()Ljava/lang/String;", "getWhitelistedPackages", "getWhitelistedSignatures", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AccessibilityThreatRules", "ComboRule", "Companion", "ImpersonationRules", "MdmIssueCodes", "MdmTrustRules", "PermissionConfig", "RiskThresholds", "ScanRules", "ScoreEntry", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ScanConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("accessibilityThreatRules")
    private final AccessibilityThreatRules accessibilityThreatRules;

    @SerializedName("blockedPackages")
    private final Set<String> blockedPackages;

    @SerializedName("blockedSignatures")
    private final Set<String> blockedSignatures;

    @SerializedName("dangerousPermissions")
    private final Map<String, PermissionConfig> dangerousPermissions;

    @SerializedName(alternate = {"mdmRules"}, value = "mdmTrustRules")
    private final MdmTrustRules mdmTrustRules;

    @SerializedName("riskThresholds")
    private final RiskThresholds riskThresholds;

    @SerializedName("scanRules")
    private final ScanRules scanRules;

    @SerializedName("trustedInstallers")
    private final Set<String> trustedInstallers;

    @SerializedName("version")
    private final String version;

    @SerializedName("whitelistedPackages")
    private final Set<String> whitelistedPackages;

    @SerializedName("whitelistedSignatures")
    private final Set<String> whitelistedSignatures;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\u0015\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003Ju\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0001J\u0013\u0010.\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0007HÖ\u0001J\t\u00101\u001a\u00020\tHÖ\u0001R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0016\u0010\u000f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00062"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$AccessibilityThreatRules;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "scanEnabledServicesOnly", "ignoreScanSkips", "baseEnabledServiceScore", "", "baseEnabledServiceIssueCode", "", "capabilityScores", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ScoreEntry;", "impersonation", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ImpersonationRules;", "sourceMismatch", "comboRules", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ComboRule;", "(ZZZILjava/lang/String;Ljava/util/Map;Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ImpersonationRules;Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ScoreEntry;Ljava/util/List;)V", "getBaseEnabledServiceIssueCode", "()Ljava/lang/String;", "getBaseEnabledServiceScore", "()I", "getCapabilityScores", "()Ljava/util/Map;", "getComboRules", "()Ljava/util/List;", "getEnabled", "()Z", "getIgnoreScanSkips", "getImpersonation", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ImpersonationRules;", "getScanEnabledServicesOnly", "getSourceMismatch", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ScoreEntry;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AccessibilityThreatRules {

        @SerializedName("baseEnabledServiceIssueCode")
        private final String baseEnabledServiceIssueCode;

        @SerializedName("baseEnabledServiceScore")
        private final int baseEnabledServiceScore;

        @SerializedName("capabilityScores")
        private final Map<String, ScoreEntry> capabilityScores;

        @SerializedName("comboRules")
        private final List<ComboRule> comboRules;

        @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
        private final boolean enabled;

        @SerializedName("ignoreScanSkips")
        private final boolean ignoreScanSkips;

        @SerializedName("impersonation")
        private final ImpersonationRules impersonation;

        @SerializedName("scanEnabledServicesOnly")
        private final boolean scanEnabledServicesOnly;

        @SerializedName("sourceMismatch")
        private final ScoreEntry sourceMismatch;

        public AccessibilityThreatRules() {
            this(false, false, false, 0, null, null, null, null, null, 511, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AccessibilityThreatRules copy$default(AccessibilityThreatRules accessibilityThreatRules, boolean z10, boolean z11, boolean z12, int i10, String str, Map map, ImpersonationRules impersonationRules, ScoreEntry scoreEntry, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z10 = accessibilityThreatRules.enabled;
            }
            if ((i11 & 2) != 0) {
                z11 = accessibilityThreatRules.scanEnabledServicesOnly;
            }
            if ((i11 & 4) != 0) {
                z12 = accessibilityThreatRules.ignoreScanSkips;
            }
            if ((i11 & 8) != 0) {
                i10 = accessibilityThreatRules.baseEnabledServiceScore;
            }
            if ((i11 & 16) != 0) {
                str = accessibilityThreatRules.baseEnabledServiceIssueCode;
            }
            if ((i11 & 32) != 0) {
                map = accessibilityThreatRules.capabilityScores;
            }
            if ((i11 & 64) != 0) {
                impersonationRules = accessibilityThreatRules.impersonation;
            }
            if ((i11 & 128) != 0) {
                scoreEntry = accessibilityThreatRules.sourceMismatch;
            }
            if ((i11 & 256) != 0) {
                list = accessibilityThreatRules.comboRules;
            }
            ScoreEntry scoreEntry2 = scoreEntry;
            List list2 = list;
            Map map2 = map;
            ImpersonationRules impersonationRules2 = impersonationRules;
            String str2 = str;
            boolean z13 = z12;
            return accessibilityThreatRules.copy(z10, z11, z13, i10, str2, map2, impersonationRules2, scoreEntry2, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getScanEnabledServicesOnly() {
            return this.scanEnabledServicesOnly;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIgnoreScanSkips() {
            return this.ignoreScanSkips;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBaseEnabledServiceScore() {
            return this.baseEnabledServiceScore;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBaseEnabledServiceIssueCode() {
            return this.baseEnabledServiceIssueCode;
        }

        public final Map<String, ScoreEntry> component6() {
            return this.capabilityScores;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final ImpersonationRules getImpersonation() {
            return this.impersonation;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final ScoreEntry getSourceMismatch() {
            return this.sourceMismatch;
        }

        public final List<ComboRule> component9() {
            return this.comboRules;
        }

        public final AccessibilityThreatRules copy(boolean enabled, boolean scanEnabledServicesOnly, boolean ignoreScanSkips, int baseEnabledServiceScore, String baseEnabledServiceIssueCode, Map<String, ScoreEntry> capabilityScores, ImpersonationRules impersonation, ScoreEntry sourceMismatch, List<ComboRule> comboRules) {
            Intrinsics.checkNotNullParameter(baseEnabledServiceIssueCode, "baseEnabledServiceIssueCode");
            Intrinsics.checkNotNullParameter(capabilityScores, "capabilityScores");
            Intrinsics.checkNotNullParameter(impersonation, "impersonation");
            Intrinsics.checkNotNullParameter(sourceMismatch, "sourceMismatch");
            Intrinsics.checkNotNullParameter(comboRules, "comboRules");
            return new AccessibilityThreatRules(enabled, scanEnabledServicesOnly, ignoreScanSkips, baseEnabledServiceScore, baseEnabledServiceIssueCode, capabilityScores, impersonation, sourceMismatch, comboRules);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccessibilityThreatRules)) {
                return false;
            }
            AccessibilityThreatRules accessibilityThreatRules = (AccessibilityThreatRules) other;
            return this.enabled == accessibilityThreatRules.enabled && this.scanEnabledServicesOnly == accessibilityThreatRules.scanEnabledServicesOnly && this.ignoreScanSkips == accessibilityThreatRules.ignoreScanSkips && this.baseEnabledServiceScore == accessibilityThreatRules.baseEnabledServiceScore && Intrinsics.areEqual(this.baseEnabledServiceIssueCode, accessibilityThreatRules.baseEnabledServiceIssueCode) && Intrinsics.areEqual(this.capabilityScores, accessibilityThreatRules.capabilityScores) && Intrinsics.areEqual(this.impersonation, accessibilityThreatRules.impersonation) && Intrinsics.areEqual(this.sourceMismatch, accessibilityThreatRules.sourceMismatch) && Intrinsics.areEqual(this.comboRules, accessibilityThreatRules.comboRules);
        }

        public final String getBaseEnabledServiceIssueCode() {
            return this.baseEnabledServiceIssueCode;
        }

        public final int getBaseEnabledServiceScore() {
            return this.baseEnabledServiceScore;
        }

        public final Map<String, ScoreEntry> getCapabilityScores() {
            return this.capabilityScores;
        }

        public final List<ComboRule> getComboRules() {
            return this.comboRules;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final boolean getIgnoreScanSkips() {
            return this.ignoreScanSkips;
        }

        public final ImpersonationRules getImpersonation() {
            return this.impersonation;
        }

        public final boolean getScanEnabledServicesOnly() {
            return this.scanEnabledServicesOnly;
        }

        public final ScoreEntry getSourceMismatch() {
            return this.sourceMismatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v17 */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        public int hashCode() {
            boolean z10 = this.enabled;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            int i10 = r10 * 31;
            boolean z11 = this.scanEnabledServicesOnly;
            ?? r11 = z11;
            if (z11) {
                r11 = 1;
            }
            int i11 = (i10 + r11) * 31;
            boolean z12 = this.ignoreScanSkips;
            return this.comboRules.hashCode() + ((this.sourceMismatch.hashCode() + ((this.impersonation.hashCode() + ((this.capabilityScores.hashCode() + YEvqLi.ihueSqAL(this.baseEnabledServiceIssueCode, Gyx10a.eszJ2B0a(this.baseEnabledServiceScore, (i11 + (z12 ? 1 : z12)) * 31, 31), 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "AccessibilityThreatRules(enabled=" + this.enabled + ", scanEnabledServicesOnly=" + this.scanEnabledServicesOnly + ", ignoreScanSkips=" + this.ignoreScanSkips + ", baseEnabledServiceScore=" + this.baseEnabledServiceScore + ", baseEnabledServiceIssueCode=" + this.baseEnabledServiceIssueCode + ", capabilityScores=" + this.capabilityScores + ", impersonation=" + this.impersonation + ", sourceMismatch=" + this.sourceMismatch + ", comboRules=" + this.comboRules + ")";
        }

        public AccessibilityThreatRules(boolean z10, boolean z11, boolean z12, int i10, String baseEnabledServiceIssueCode, Map<String, ScoreEntry> capabilityScores, ImpersonationRules impersonation, ScoreEntry sourceMismatch, List<ComboRule> comboRules) {
            Intrinsics.checkNotNullParameter(baseEnabledServiceIssueCode, "baseEnabledServiceIssueCode");
            Intrinsics.checkNotNullParameter(capabilityScores, "capabilityScores");
            Intrinsics.checkNotNullParameter(impersonation, "impersonation");
            Intrinsics.checkNotNullParameter(sourceMismatch, "sourceMismatch");
            Intrinsics.checkNotNullParameter(comboRules, "comboRules");
            this.enabled = z10;
            this.scanEnabledServicesOnly = z11;
            this.ignoreScanSkips = z12;
            this.baseEnabledServiceScore = i10;
            this.baseEnabledServiceIssueCode = baseEnabledServiceIssueCode;
            this.capabilityScores = capabilityScores;
            this.impersonation = impersonation;
            this.sourceMismatch = sourceMismatch;
            this.comboRules = comboRules;
        }

        public /* synthetic */ AccessibilityThreatRules(boolean z10, boolean z11, boolean z12, int i10, String str, Map map, ImpersonationRules impersonationRules, ScoreEntry scoreEntry, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? true : z11, (i11 & 4) == 0 ? z12 : true, (i11 & 8) != 0 ? 10 : i10, (i11 & 16) != 0 ? "ACC_00" : str, (i11 & 32) != 0 ? MapsKt.emptyMap() : map, (i11 & 64) != 0 ? new ImpersonationRules(null, 0, null, 7, null) : impersonationRules, (i11 & 128) != 0 ? new ScoreEntry(0, "ACC_11") : scoreEntry, (i11 & 256) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ComboRule;", "", "id", "", "requires", "", "bonus", "", "label", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V", "getBonus", "()I", "getId", "()Ljava/lang/String;", "getLabel", "getRequires", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ComboRule {

        @SerializedName("bonus")
        private final int bonus;

        @SerializedName("id")
        private final String id;

        @SerializedName("label")
        private final String label;

        @SerializedName("requires")
        private final List<String> requires;

        public ComboRule() {
            this(null, null, 0, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ComboRule copy$default(ComboRule comboRule, String str, List list, int i10, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = comboRule.id;
            }
            if ((i11 & 2) != 0) {
                list = comboRule.requires;
            }
            if ((i11 & 4) != 0) {
                i10 = comboRule.bonus;
            }
            if ((i11 & 8) != 0) {
                str2 = comboRule.label;
            }
            return comboRule.copy(str, list, i10, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<String> component2() {
            return this.requires;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBonus() {
            return this.bonus;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final ComboRule copy(String id2, List<String> requires, int bonus, String label) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(requires, "requires");
            Intrinsics.checkNotNullParameter(label, "label");
            return new ComboRule(id2, requires, bonus, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ComboRule)) {
                return false;
            }
            ComboRule comboRule = (ComboRule) other;
            return Intrinsics.areEqual(this.id, comboRule.id) && Intrinsics.areEqual(this.requires, comboRule.requires) && this.bonus == comboRule.bonus && Intrinsics.areEqual(this.label, comboRule.label);
        }

        public final int getBonus() {
            return this.bonus;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        public final List<String> getRequires() {
            return this.requires;
        }

        public int hashCode() {
            return this.label.hashCode() + Gyx10a.eszJ2B0a(this.bonus, (this.requires.hashCode() + (this.id.hashCode() * 31)) * 31, 31);
        }

        public String toString() {
            return "ComboRule(id=" + this.id + ", requires=" + this.requires + ", bonus=" + this.bonus + ", label=" + this.label + ")";
        }

        public ComboRule(String id2, List<String> requires, int i10, String label) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(requires, "requires");
            Intrinsics.checkNotNullParameter(label, "label");
            this.id = id2;
            this.requires = requires;
            this.bonus = i10;
            this.label = label;
        }

        public /* synthetic */ ComboRule(String str, List list, int i10, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? CollectionsKt.emptyList() : list, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? "" : str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$Companion;", "", "()V", "fromJson", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration;", "json", "", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScanConfiguration fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                Object objFromJson = new Gson().fromJson(json, (Class<Object>) ScanConfiguration.class);
                Intrinsics.checkNotNull(objFromJson);
                return (ScanConfiguration) objFromJson;
            } catch (Exception e10) {
                e10.printStackTrace();
                return new ScanConfiguration(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0002\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ImpersonationRules;", "", "labels", "", "", ContactsConstant.SCORE, "", "issueCode", "(Ljava/util/List;ILjava/lang/String;)V", "getIssueCode", "()Ljava/lang/String;", "getLabels", "()Ljava/util/List;", "getScore", "()I", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ImpersonationRules {

        @SerializedName("issueCode")
        private final String issueCode;

        @SerializedName("labels")
        private final List<String> labels;

        @SerializedName(ContactsConstant.SCORE)
        private final int score;

        public ImpersonationRules() {
            this(null, 0, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ImpersonationRules copy$default(ImpersonationRules impersonationRules, List list, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = impersonationRules.labels;
            }
            if ((i11 & 2) != 0) {
                i10 = impersonationRules.score;
            }
            if ((i11 & 4) != 0) {
                str = impersonationRules.issueCode;
            }
            return impersonationRules.copy(list, i10, str);
        }

        public final List<String> component1() {
            return this.labels;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIssueCode() {
            return this.issueCode;
        }

        public final ImpersonationRules copy(List<String> labels, int score, String issueCode) {
            Intrinsics.checkNotNullParameter(labels, "labels");
            Intrinsics.checkNotNullParameter(issueCode, "issueCode");
            return new ImpersonationRules(labels, score, issueCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpersonationRules)) {
                return false;
            }
            ImpersonationRules impersonationRules = (ImpersonationRules) other;
            return Intrinsics.areEqual(this.labels, impersonationRules.labels) && this.score == impersonationRules.score && Intrinsics.areEqual(this.issueCode, impersonationRules.issueCode);
        }

        public final String getIssueCode() {
            return this.issueCode;
        }

        public final List<String> getLabels() {
            return this.labels;
        }

        public final int getScore() {
            return this.score;
        }

        public int hashCode() {
            return this.issueCode.hashCode() + Gyx10a.eszJ2B0a(this.score, this.labels.hashCode() * 31, 31);
        }

        public String toString() {
            return "ImpersonationRules(labels=" + this.labels + ", score=" + this.score + ", issueCode=" + this.issueCode + ")";
        }

        public ImpersonationRules(List<String> labels, int i10, String issueCode) {
            Intrinsics.checkNotNullParameter(labels, "labels");
            Intrinsics.checkNotNullParameter(issueCode, "issueCode");
            this.labels = labels;
            this.score = i10;
            this.issueCode = issueCode;
        }

        public /* synthetic */ ImpersonationRules(List list, int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? CollectionsKt.emptyList() : list, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? "ACC_10" : str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$MdmIssueCodes;", "", "deviceOwner", "", "profileOwner", "signedActiveAdmin", "unverifiedActiveAdmin", "mdmInstalledApp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceOwner", "()Ljava/lang/String;", "getMdmInstalledApp", "getProfileOwner", "getSignedActiveAdmin", "getUnverifiedActiveAdmin", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MdmIssueCodes {

        @SerializedName("deviceOwner")
        private final String deviceOwner;

        @SerializedName("mdmInstalledApp")
        private final String mdmInstalledApp;

        @SerializedName("profileOwner")
        private final String profileOwner;

        @SerializedName("signedActiveAdmin")
        private final String signedActiveAdmin;

        @SerializedName("unverifiedActiveAdmin")
        private final String unverifiedActiveAdmin;

        public MdmIssueCodes() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ MdmIssueCodes copy$default(MdmIssueCodes mdmIssueCodes, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = mdmIssueCodes.deviceOwner;
            }
            if ((i10 & 2) != 0) {
                str2 = mdmIssueCodes.profileOwner;
            }
            if ((i10 & 4) != 0) {
                str3 = mdmIssueCodes.signedActiveAdmin;
            }
            if ((i10 & 8) != 0) {
                str4 = mdmIssueCodes.unverifiedActiveAdmin;
            }
            if ((i10 & 16) != 0) {
                str5 = mdmIssueCodes.mdmInstalledApp;
            }
            String str6 = str5;
            String str7 = str3;
            return mdmIssueCodes.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeviceOwner() {
            return this.deviceOwner;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProfileOwner() {
            return this.profileOwner;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSignedActiveAdmin() {
            return this.signedActiveAdmin;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUnverifiedActiveAdmin() {
            return this.unverifiedActiveAdmin;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMdmInstalledApp() {
            return this.mdmInstalledApp;
        }

        public final MdmIssueCodes copy(String deviceOwner, String profileOwner, String signedActiveAdmin, String unverifiedActiveAdmin, String mdmInstalledApp) {
            Intrinsics.checkNotNullParameter(deviceOwner, "deviceOwner");
            Intrinsics.checkNotNullParameter(profileOwner, "profileOwner");
            Intrinsics.checkNotNullParameter(signedActiveAdmin, "signedActiveAdmin");
            Intrinsics.checkNotNullParameter(unverifiedActiveAdmin, "unverifiedActiveAdmin");
            Intrinsics.checkNotNullParameter(mdmInstalledApp, "mdmInstalledApp");
            return new MdmIssueCodes(deviceOwner, profileOwner, signedActiveAdmin, unverifiedActiveAdmin, mdmInstalledApp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MdmIssueCodes)) {
                return false;
            }
            MdmIssueCodes mdmIssueCodes = (MdmIssueCodes) other;
            return Intrinsics.areEqual(this.deviceOwner, mdmIssueCodes.deviceOwner) && Intrinsics.areEqual(this.profileOwner, mdmIssueCodes.profileOwner) && Intrinsics.areEqual(this.signedActiveAdmin, mdmIssueCodes.signedActiveAdmin) && Intrinsics.areEqual(this.unverifiedActiveAdmin, mdmIssueCodes.unverifiedActiveAdmin) && Intrinsics.areEqual(this.mdmInstalledApp, mdmIssueCodes.mdmInstalledApp);
        }

        public final String getDeviceOwner() {
            return this.deviceOwner;
        }

        public final String getMdmInstalledApp() {
            return this.mdmInstalledApp;
        }

        public final String getProfileOwner() {
            return this.profileOwner;
        }

        public final String getSignedActiveAdmin() {
            return this.signedActiveAdmin;
        }

        public final String getUnverifiedActiveAdmin() {
            return this.unverifiedActiveAdmin;
        }

        public int hashCode() {
            return this.mdmInstalledApp.hashCode() + YEvqLi.ihueSqAL(this.unverifiedActiveAdmin, YEvqLi.ihueSqAL(this.signedActiveAdmin, YEvqLi.ihueSqAL(this.profileOwner, this.deviceOwner.hashCode() * 31, 31), 31), 31);
        }

        public String toString() {
            return "MdmIssueCodes(deviceOwner=" + this.deviceOwner + ", profileOwner=" + this.profileOwner + ", signedActiveAdmin=" + this.signedActiveAdmin + ", unverifiedActiveAdmin=" + this.unverifiedActiveAdmin + ", mdmInstalledApp=" + this.mdmInstalledApp + ")";
        }

        public MdmIssueCodes(String deviceOwner, String profileOwner, String signedActiveAdmin, String unverifiedActiveAdmin, String mdmInstalledApp) {
            Intrinsics.checkNotNullParameter(deviceOwner, "deviceOwner");
            Intrinsics.checkNotNullParameter(profileOwner, "profileOwner");
            Intrinsics.checkNotNullParameter(signedActiveAdmin, "signedActiveAdmin");
            Intrinsics.checkNotNullParameter(unverifiedActiveAdmin, "unverifiedActiveAdmin");
            Intrinsics.checkNotNullParameter(mdmInstalledApp, "mdmInstalledApp");
            this.deviceOwner = deviceOwner;
            this.profileOwner = profileOwner;
            this.signedActiveAdmin = signedActiveAdmin;
            this.unverifiedActiveAdmin = unverifiedActiveAdmin;
            this.mdmInstalledApp = mdmInstalledApp;
        }

        public /* synthetic */ MdmIssueCodes(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "MDM_1" : str, (i10 & 2) != 0 ? "MDM_2" : str2, (i10 & 4) != 0 ? "MDM_3" : str3, (i10 & 8) != 0 ? "MDM_4" : str4, (i10 & 16) != 0 ? "MDM_5" : str5);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\tHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$MdmTrustRules;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "trustDeviceOwner", "trustProfileOwner", "legacyAdminRequiresSignature", "trustMdmInstalledApps", "unverifiedActiveAdminScore", "", "issueCodes", "Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$MdmIssueCodes;", "(ZZZZZILai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$MdmIssueCodes;)V", "getEnabled", "()Z", "getIssueCodes", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$MdmIssueCodes;", "getLegacyAdminRequiresSignature", "getTrustDeviceOwner", "getTrustMdmInstalledApps", "getTrustProfileOwner", "getUnverifiedActiveAdminScore", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MdmTrustRules {

        @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
        private final boolean enabled;

        @SerializedName("issueCodes")
        private final MdmIssueCodes issueCodes;

        @SerializedName("legacyAdminRequiresSignature")
        private final boolean legacyAdminRequiresSignature;

        @SerializedName("trustDeviceOwner")
        private final boolean trustDeviceOwner;

        @SerializedName("trustMdmInstalledApps")
        private final boolean trustMdmInstalledApps;

        @SerializedName("trustProfileOwner")
        private final boolean trustProfileOwner;

        @SerializedName("unverifiedActiveAdminScore")
        private final int unverifiedActiveAdminScore;

        public MdmTrustRules() {
            this(false, false, false, false, false, 0, null, 127, null);
        }

        public static /* synthetic */ MdmTrustRules copy$default(MdmTrustRules mdmTrustRules, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, MdmIssueCodes mdmIssueCodes, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z10 = mdmTrustRules.enabled;
            }
            if ((i11 & 2) != 0) {
                z11 = mdmTrustRules.trustDeviceOwner;
            }
            if ((i11 & 4) != 0) {
                z12 = mdmTrustRules.trustProfileOwner;
            }
            if ((i11 & 8) != 0) {
                z13 = mdmTrustRules.legacyAdminRequiresSignature;
            }
            if ((i11 & 16) != 0) {
                z14 = mdmTrustRules.trustMdmInstalledApps;
            }
            if ((i11 & 32) != 0) {
                i10 = mdmTrustRules.unverifiedActiveAdminScore;
            }
            if ((i11 & 64) != 0) {
                mdmIssueCodes = mdmTrustRules.issueCodes;
            }
            int i12 = i10;
            MdmIssueCodes mdmIssueCodes2 = mdmIssueCodes;
            boolean z15 = z14;
            boolean z16 = z12;
            return mdmTrustRules.copy(z10, z11, z16, z13, z15, i12, mdmIssueCodes2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTrustDeviceOwner() {
            return this.trustDeviceOwner;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTrustProfileOwner() {
            return this.trustProfileOwner;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getLegacyAdminRequiresSignature() {
            return this.legacyAdminRequiresSignature;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getTrustMdmInstalledApps() {
            return this.trustMdmInstalledApps;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getUnverifiedActiveAdminScore() {
            return this.unverifiedActiveAdminScore;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MdmIssueCodes getIssueCodes() {
            return this.issueCodes;
        }

        public final MdmTrustRules copy(boolean enabled, boolean trustDeviceOwner, boolean trustProfileOwner, boolean legacyAdminRequiresSignature, boolean trustMdmInstalledApps, int unverifiedActiveAdminScore, MdmIssueCodes issueCodes) {
            Intrinsics.checkNotNullParameter(issueCodes, "issueCodes");
            return new MdmTrustRules(enabled, trustDeviceOwner, trustProfileOwner, legacyAdminRequiresSignature, trustMdmInstalledApps, unverifiedActiveAdminScore, issueCodes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MdmTrustRules)) {
                return false;
            }
            MdmTrustRules mdmTrustRules = (MdmTrustRules) other;
            return this.enabled == mdmTrustRules.enabled && this.trustDeviceOwner == mdmTrustRules.trustDeviceOwner && this.trustProfileOwner == mdmTrustRules.trustProfileOwner && this.legacyAdminRequiresSignature == mdmTrustRules.legacyAdminRequiresSignature && this.trustMdmInstalledApps == mdmTrustRules.trustMdmInstalledApps && this.unverifiedActiveAdminScore == mdmTrustRules.unverifiedActiveAdminScore && Intrinsics.areEqual(this.issueCodes, mdmTrustRules.issueCodes);
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final MdmIssueCodes getIssueCodes() {
            return this.issueCodes;
        }

        public final boolean getLegacyAdminRequiresSignature() {
            return this.legacyAdminRequiresSignature;
        }

        public final boolean getTrustDeviceOwner() {
            return this.trustDeviceOwner;
        }

        public final boolean getTrustMdmInstalledApps() {
            return this.trustMdmInstalledApps;
        }

        public final boolean getTrustProfileOwner() {
            return this.trustProfileOwner;
        }

        public final int getUnverifiedActiveAdminScore() {
            return this.unverifiedActiveAdminScore;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v3, types: [int] */
        /* JADX WARN: Type inference failed for: r3v5, types: [int] */
        /* JADX WARN: Type inference failed for: r3v7 */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        public int hashCode() {
            boolean z10 = this.enabled;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            int i10 = r10 * 31;
            boolean z11 = this.trustDeviceOwner;
            ?? r11 = z11;
            if (z11) {
                r11 = 1;
            }
            int i11 = (i10 + r11) * 31;
            boolean z12 = this.trustProfileOwner;
            ?? r12 = z12;
            if (z12) {
                r12 = 1;
            }
            int i12 = (i11 + r12) * 31;
            boolean z13 = this.legacyAdminRequiresSignature;
            ?? r13 = z13;
            if (z13) {
                r13 = 1;
            }
            int i13 = (i12 + r13) * 31;
            boolean z14 = this.trustMdmInstalledApps;
            return this.issueCodes.hashCode() + Gyx10a.eszJ2B0a(this.unverifiedActiveAdminScore, (i13 + (z14 ? 1 : z14)) * 31, 31);
        }

        public String toString() {
            return "MdmTrustRules(enabled=" + this.enabled + ", trustDeviceOwner=" + this.trustDeviceOwner + ", trustProfileOwner=" + this.trustProfileOwner + ", legacyAdminRequiresSignature=" + this.legacyAdminRequiresSignature + ", trustMdmInstalledApps=" + this.trustMdmInstalledApps + ", unverifiedActiveAdminScore=" + this.unverifiedActiveAdminScore + ", issueCodes=" + this.issueCodes + ")";
        }

        public MdmTrustRules(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, MdmIssueCodes issueCodes) {
            Intrinsics.checkNotNullParameter(issueCodes, "issueCodes");
            this.enabled = z10;
            this.trustDeviceOwner = z11;
            this.trustProfileOwner = z12;
            this.legacyAdminRequiresSignature = z13;
            this.trustMdmInstalledApps = z14;
            this.unverifiedActiveAdminScore = i10;
            this.issueCodes = issueCodes;
        }

        public /* synthetic */ MdmTrustRules(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, MdmIssueCodes mdmIssueCodes, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? true : z12, (i11 & 8) != 0 ? true : z13, (i11 & 16) == 0 ? z14 : true, (i11 & 32) != 0 ? 10 : i10, (i11 & 64) != 0 ? new MdmIssueCodes(null, null, null, null, null, 31, null) : mdmIssueCodes);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$PermissionConfig;", "", ContactsConstant.SCORE, "", "issueCode", "", "(ILjava/lang/String;)V", "getIssueCode", "()Ljava/lang/String;", "getScore", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PermissionConfig {

        @SerializedName("issueCode")
        private final String issueCode;

        @SerializedName(ContactsConstant.SCORE)
        private final int score;

        public PermissionConfig() {
            this(0, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ PermissionConfig copy$default(PermissionConfig permissionConfig, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = permissionConfig.score;
            }
            if ((i11 & 2) != 0) {
                str = permissionConfig.issueCode;
            }
            return permissionConfig.copy(i10, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIssueCode() {
            return this.issueCode;
        }

        public final PermissionConfig copy(int score, String issueCode) {
            Intrinsics.checkNotNullParameter(issueCode, "issueCode");
            return new PermissionConfig(score, issueCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PermissionConfig)) {
                return false;
            }
            PermissionConfig permissionConfig = (PermissionConfig) other;
            return this.score == permissionConfig.score && Intrinsics.areEqual(this.issueCode, permissionConfig.issueCode);
        }

        public final String getIssueCode() {
            return this.issueCode;
        }

        public final int getScore() {
            return this.score;
        }

        public int hashCode() {
            return this.issueCode.hashCode() + (Integer.hashCode(this.score) * 31);
        }

        public String toString() {
            return "PermissionConfig(score=" + this.score + ", issueCode=" + this.issueCode + ")";
        }

        public PermissionConfig(int i10, String issueCode) {
            Intrinsics.checkNotNullParameter(issueCode, "issueCode");
            this.score = i10;
            this.issueCode = issueCode;
        }

        public /* synthetic */ PermissionConfig(int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$RiskThresholds;", "", "highRisk", "", "mediumRisk", "lowRisk", "(III)V", "getHighRisk", "()I", "getLowRisk", "getMediumRisk", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RiskThresholds {

        @SerializedName("highRisk")
        private final int highRisk;

        @SerializedName("lowRisk")
        private final int lowRisk;

        @SerializedName("mediumRisk")
        private final int mediumRisk;

        public RiskThresholds() {
            this(0, 0, 0, 7, null);
        }

        public static /* synthetic */ RiskThresholds copy$default(RiskThresholds riskThresholds, int i10, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i10 = riskThresholds.highRisk;
            }
            if ((i13 & 2) != 0) {
                i11 = riskThresholds.mediumRisk;
            }
            if ((i13 & 4) != 0) {
                i12 = riskThresholds.lowRisk;
            }
            return riskThresholds.copy(i10, i11, i12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getHighRisk() {
            return this.highRisk;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMediumRisk() {
            return this.mediumRisk;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getLowRisk() {
            return this.lowRisk;
        }

        public final RiskThresholds copy(int highRisk, int mediumRisk, int lowRisk) {
            return new RiskThresholds(highRisk, mediumRisk, lowRisk);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RiskThresholds)) {
                return false;
            }
            RiskThresholds riskThresholds = (RiskThresholds) other;
            return this.highRisk == riskThresholds.highRisk && this.mediumRisk == riskThresholds.mediumRisk && this.lowRisk == riskThresholds.lowRisk;
        }

        public final int getHighRisk() {
            return this.highRisk;
        }

        public final int getLowRisk() {
            return this.lowRisk;
        }

        public final int getMediumRisk() {
            return this.mediumRisk;
        }

        public int hashCode() {
            return Integer.hashCode(this.lowRisk) + Gyx10a.eszJ2B0a(this.mediumRisk, Integer.hashCode(this.highRisk) * 31, 31);
        }

        public String toString() {
            return "RiskThresholds(highRisk=" + this.highRisk + ", mediumRisk=" + this.mediumRisk + ", lowRisk=" + this.lowRisk + ")";
        }

        public RiskThresholds(int i10, int i11, int i12) {
            this.highRisk = i10;
            this.mediumRisk = i11;
            this.lowRisk = i12;
        }

        public /* synthetic */ RiskThresholds(int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? 80 : i10, (i13 & 2) != 0 ? 60 : i11, (i13 & 4) != 0 ? 50 : i12);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ScanRules;", "", "unknownSourceScore", "", "unknownSourceIssueCode", "", "skipSystemApps", "", "skipAppsWithLauncher", "checkSystemSignature", "(ILjava/lang/String;ZZZ)V", "getCheckSystemSignature", "()Z", "getSkipAppsWithLauncher", "getSkipSystemApps", "getUnknownSourceIssueCode", "()Ljava/lang/String;", "getUnknownSourceScore", "()I", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ScanRules {

        @SerializedName("checkSystemSignature")
        private final boolean checkSystemSignature;

        @SerializedName("skipAppsWithLauncher")
        private final boolean skipAppsWithLauncher;

        @SerializedName("skipSystemApps")
        private final boolean skipSystemApps;

        @SerializedName("unknownSourceIssueCode")
        private final String unknownSourceIssueCode;

        @SerializedName("unknownSourceScore")
        private final int unknownSourceScore;

        public ScanRules() {
            this(0, null, false, false, false, 31, null);
        }

        public static /* synthetic */ ScanRules copy$default(ScanRules scanRules, int i10, String str, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = scanRules.unknownSourceScore;
            }
            if ((i11 & 2) != 0) {
                str = scanRules.unknownSourceIssueCode;
            }
            if ((i11 & 4) != 0) {
                z10 = scanRules.skipSystemApps;
            }
            if ((i11 & 8) != 0) {
                z11 = scanRules.skipAppsWithLauncher;
            }
            if ((i11 & 16) != 0) {
                z12 = scanRules.checkSystemSignature;
            }
            boolean z13 = z12;
            boolean z14 = z10;
            return scanRules.copy(i10, str, z14, z11, z13);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getUnknownSourceScore() {
            return this.unknownSourceScore;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUnknownSourceIssueCode() {
            return this.unknownSourceIssueCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getSkipSystemApps() {
            return this.skipSystemApps;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSkipAppsWithLauncher() {
            return this.skipAppsWithLauncher;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getCheckSystemSignature() {
            return this.checkSystemSignature;
        }

        public final ScanRules copy(int unknownSourceScore, String unknownSourceIssueCode, boolean skipSystemApps, boolean skipAppsWithLauncher, boolean checkSystemSignature) {
            Intrinsics.checkNotNullParameter(unknownSourceIssueCode, "unknownSourceIssueCode");
            return new ScanRules(unknownSourceScore, unknownSourceIssueCode, skipSystemApps, skipAppsWithLauncher, checkSystemSignature);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScanRules)) {
                return false;
            }
            ScanRules scanRules = (ScanRules) other;
            return this.unknownSourceScore == scanRules.unknownSourceScore && Intrinsics.areEqual(this.unknownSourceIssueCode, scanRules.unknownSourceIssueCode) && this.skipSystemApps == scanRules.skipSystemApps && this.skipAppsWithLauncher == scanRules.skipAppsWithLauncher && this.checkSystemSignature == scanRules.checkSystemSignature;
        }

        public final boolean getCheckSystemSignature() {
            return this.checkSystemSignature;
        }

        public final boolean getSkipAppsWithLauncher() {
            return this.skipAppsWithLauncher;
        }

        public final boolean getSkipSystemApps() {
            return this.skipSystemApps;
        }

        public final String getUnknownSourceIssueCode() {
            return this.unknownSourceIssueCode;
        }

        public final int getUnknownSourceScore() {
            return this.unknownSourceScore;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v4, types: [int] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v8 */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2 */
        public int hashCode() {
            int iIhueSqAL = YEvqLi.ihueSqAL(this.unknownSourceIssueCode, Integer.hashCode(this.unknownSourceScore) * 31, 31);
            boolean z10 = this.skipSystemApps;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            int i10 = (iIhueSqAL + r10) * 31;
            boolean z11 = this.skipAppsWithLauncher;
            ?? r11 = z11;
            if (z11) {
                r11 = 1;
            }
            int i11 = (i10 + r11) * 31;
            boolean z12 = this.checkSystemSignature;
            return i11 + (z12 ? 1 : z12);
        }

        public String toString() {
            return "ScanRules(unknownSourceScore=" + this.unknownSourceScore + ", unknownSourceIssueCode=" + this.unknownSourceIssueCode + ", skipSystemApps=" + this.skipSystemApps + ", skipAppsWithLauncher=" + this.skipAppsWithLauncher + ", checkSystemSignature=" + this.checkSystemSignature + ")";
        }

        public ScanRules(int i10, String unknownSourceIssueCode, boolean z10, boolean z11, boolean z12) {
            Intrinsics.checkNotNullParameter(unknownSourceIssueCode, "unknownSourceIssueCode");
            this.unknownSourceScore = i10;
            this.unknownSourceIssueCode = unknownSourceIssueCode;
            this.skipSystemApps = z10;
            this.skipAppsWithLauncher = z11;
            this.checkSystemSignature = z12;
        }

        public /* synthetic */ ScanRules(int i10, String str, boolean z10, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 20 : i10, (i11 & 2) != 0 ? "SRC_001" : str, (i11 & 4) != 0 ? true : z10, (i11 & 8) != 0 ? true : z11, (i11 & 16) != 0 ? true : z12);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ScanConfiguration$ScoreEntry;", "", ContactsConstant.SCORE, "", "issueCode", "", "(ILjava/lang/String;)V", "getIssueCode", "()Ljava/lang/String;", "getScore", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ScoreEntry {

        @SerializedName("issueCode")
        private final String issueCode;

        @SerializedName(ContactsConstant.SCORE)
        private final int score;

        public ScoreEntry() {
            this(0, null, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ScoreEntry copy$default(ScoreEntry scoreEntry, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = scoreEntry.score;
            }
            if ((i11 & 2) != 0) {
                str = scoreEntry.issueCode;
            }
            return scoreEntry.copy(i10, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIssueCode() {
            return this.issueCode;
        }

        public final ScoreEntry copy(int score, String issueCode) {
            Intrinsics.checkNotNullParameter(issueCode, "issueCode");
            return new ScoreEntry(score, issueCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScoreEntry)) {
                return false;
            }
            ScoreEntry scoreEntry = (ScoreEntry) other;
            return this.score == scoreEntry.score && Intrinsics.areEqual(this.issueCode, scoreEntry.issueCode);
        }

        public final String getIssueCode() {
            return this.issueCode;
        }

        public final int getScore() {
            return this.score;
        }

        public int hashCode() {
            return this.issueCode.hashCode() + (Integer.hashCode(this.score) * 31);
        }

        public String toString() {
            return "ScoreEntry(score=" + this.score + ", issueCode=" + this.issueCode + ")";
        }

        public ScoreEntry(int i10, String issueCode) {
            Intrinsics.checkNotNullParameter(issueCode, "issueCode");
            this.score = i10;
            this.issueCode = issueCode;
        }

        public /* synthetic */ ScoreEntry(int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str);
        }
    }

    public ScanConfiguration() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanConfiguration copy$default(ScanConfiguration scanConfiguration, String str, Map map, Set set, Set set2, Set set3, RiskThresholds riskThresholds, ScanRules scanRules, Set set4, Set set5, MdmTrustRules mdmTrustRules, AccessibilityThreatRules accessibilityThreatRules, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = scanConfiguration.version;
        }
        if ((i10 & 2) != 0) {
            map = scanConfiguration.dangerousPermissions;
        }
        if ((i10 & 4) != 0) {
            set = scanConfiguration.trustedInstallers;
        }
        if ((i10 & 8) != 0) {
            set2 = scanConfiguration.blockedSignatures;
        }
        if ((i10 & 16) != 0) {
            set3 = scanConfiguration.whitelistedSignatures;
        }
        if ((i10 & 32) != 0) {
            riskThresholds = scanConfiguration.riskThresholds;
        }
        if ((i10 & 64) != 0) {
            scanRules = scanConfiguration.scanRules;
        }
        if ((i10 & 128) != 0) {
            set4 = scanConfiguration.whitelistedPackages;
        }
        if ((i10 & 256) != 0) {
            set5 = scanConfiguration.blockedPackages;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            mdmTrustRules = scanConfiguration.mdmTrustRules;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            accessibilityThreatRules = scanConfiguration.accessibilityThreatRules;
        }
        MdmTrustRules mdmTrustRules2 = mdmTrustRules;
        AccessibilityThreatRules accessibilityThreatRules2 = accessibilityThreatRules;
        Set set6 = set4;
        Set set7 = set5;
        RiskThresholds riskThresholds2 = riskThresholds;
        ScanRules scanRules2 = scanRules;
        Set set8 = set3;
        Set set9 = set;
        return scanConfiguration.copy(str, map, set9, set2, set8, riskThresholds2, scanRules2, set6, set7, mdmTrustRules2, accessibilityThreatRules2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MdmTrustRules getMdmTrustRules() {
        return this.mdmTrustRules;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AccessibilityThreatRules getAccessibilityThreatRules() {
        return this.accessibilityThreatRules;
    }

    public final Map<String, PermissionConfig> component2() {
        return this.dangerousPermissions;
    }

    public final Set<String> component3() {
        return this.trustedInstallers;
    }

    public final Set<String> component4() {
        return this.blockedSignatures;
    }

    public final Set<String> component5() {
        return this.whitelistedSignatures;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RiskThresholds getRiskThresholds() {
        return this.riskThresholds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ScanRules getScanRules() {
        return this.scanRules;
    }

    public final Set<String> component8() {
        return this.whitelistedPackages;
    }

    public final Set<String> component9() {
        return this.blockedPackages;
    }

    public final ScanConfiguration copy(String version, Map<String, PermissionConfig> dangerousPermissions, Set<String> trustedInstallers, Set<String> blockedSignatures, Set<String> whitelistedSignatures, RiskThresholds riskThresholds, ScanRules scanRules, Set<String> whitelistedPackages, Set<String> blockedPackages, MdmTrustRules mdmTrustRules, AccessibilityThreatRules accessibilityThreatRules) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(dangerousPermissions, "dangerousPermissions");
        Intrinsics.checkNotNullParameter(trustedInstallers, "trustedInstallers");
        Intrinsics.checkNotNullParameter(blockedSignatures, "blockedSignatures");
        Intrinsics.checkNotNullParameter(whitelistedSignatures, "whitelistedSignatures");
        Intrinsics.checkNotNullParameter(riskThresholds, "riskThresholds");
        Intrinsics.checkNotNullParameter(scanRules, "scanRules");
        Intrinsics.checkNotNullParameter(whitelistedPackages, "whitelistedPackages");
        Intrinsics.checkNotNullParameter(blockedPackages, "blockedPackages");
        Intrinsics.checkNotNullParameter(mdmTrustRules, "mdmTrustRules");
        Intrinsics.checkNotNullParameter(accessibilityThreatRules, "accessibilityThreatRules");
        return new ScanConfiguration(version, dangerousPermissions, trustedInstallers, blockedSignatures, whitelistedSignatures, riskThresholds, scanRules, whitelistedPackages, blockedPackages, mdmTrustRules, accessibilityThreatRules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanConfiguration)) {
            return false;
        }
        ScanConfiguration scanConfiguration = (ScanConfiguration) other;
        return Intrinsics.areEqual(this.version, scanConfiguration.version) && Intrinsics.areEqual(this.dangerousPermissions, scanConfiguration.dangerousPermissions) && Intrinsics.areEqual(this.trustedInstallers, scanConfiguration.trustedInstallers) && Intrinsics.areEqual(this.blockedSignatures, scanConfiguration.blockedSignatures) && Intrinsics.areEqual(this.whitelistedSignatures, scanConfiguration.whitelistedSignatures) && Intrinsics.areEqual(this.riskThresholds, scanConfiguration.riskThresholds) && Intrinsics.areEqual(this.scanRules, scanConfiguration.scanRules) && Intrinsics.areEqual(this.whitelistedPackages, scanConfiguration.whitelistedPackages) && Intrinsics.areEqual(this.blockedPackages, scanConfiguration.blockedPackages) && Intrinsics.areEqual(this.mdmTrustRules, scanConfiguration.mdmTrustRules) && Intrinsics.areEqual(this.accessibilityThreatRules, scanConfiguration.accessibilityThreatRules);
    }

    public final AccessibilityThreatRules getAccessibilityThreatRules() {
        return this.accessibilityThreatRules;
    }

    public final Set<String> getBlockedPackages() {
        return this.blockedPackages;
    }

    public final Set<String> getBlockedSignatures() {
        return this.blockedSignatures;
    }

    public final Map<String, PermissionConfig> getDangerousPermissions() {
        return this.dangerousPermissions;
    }

    public final MdmTrustRules getMdmTrustRules() {
        return this.mdmTrustRules;
    }

    public final RiskThresholds getRiskThresholds() {
        return this.riskThresholds;
    }

    public final ScanRules getScanRules() {
        return this.scanRules;
    }

    public final Set<String> getTrustedInstallers() {
        return this.trustedInstallers;
    }

    public final String getVersion() {
        return this.version;
    }

    public final Set<String> getWhitelistedPackages() {
        return this.whitelistedPackages;
    }

    public final Set<String> getWhitelistedSignatures() {
        return this.whitelistedSignatures;
    }

    public int hashCode() {
        return this.accessibilityThreatRules.hashCode() + ((this.mdmTrustRules.hashCode() + ((this.blockedPackages.hashCode() + ((this.whitelistedPackages.hashCode() + ((this.scanRules.hashCode() + ((this.riskThresholds.hashCode() + ((this.whitelistedSignatures.hashCode() + ((this.blockedSignatures.hashCode() + ((this.trustedInstallers.hashCode() + ((this.dangerousPermissions.hashCode() + (this.version.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ScanConfiguration(version=" + this.version + ", dangerousPermissions=" + this.dangerousPermissions + ", trustedInstallers=" + this.trustedInstallers + ", blockedSignatures=" + this.blockedSignatures + ", whitelistedSignatures=" + this.whitelistedSignatures + ", riskThresholds=" + this.riskThresholds + ", scanRules=" + this.scanRules + ", whitelistedPackages=" + this.whitelistedPackages + ", blockedPackages=" + this.blockedPackages + ", mdmTrustRules=" + this.mdmTrustRules + ", accessibilityThreatRules=" + this.accessibilityThreatRules + ")";
    }

    public ScanConfiguration(String version, Map<String, PermissionConfig> dangerousPermissions, Set<String> trustedInstallers, Set<String> blockedSignatures, Set<String> whitelistedSignatures, RiskThresholds riskThresholds, ScanRules scanRules, Set<String> whitelistedPackages, Set<String> blockedPackages, MdmTrustRules mdmTrustRules, AccessibilityThreatRules accessibilityThreatRules) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(dangerousPermissions, "dangerousPermissions");
        Intrinsics.checkNotNullParameter(trustedInstallers, "trustedInstallers");
        Intrinsics.checkNotNullParameter(blockedSignatures, "blockedSignatures");
        Intrinsics.checkNotNullParameter(whitelistedSignatures, "whitelistedSignatures");
        Intrinsics.checkNotNullParameter(riskThresholds, "riskThresholds");
        Intrinsics.checkNotNullParameter(scanRules, "scanRules");
        Intrinsics.checkNotNullParameter(whitelistedPackages, "whitelistedPackages");
        Intrinsics.checkNotNullParameter(blockedPackages, "blockedPackages");
        Intrinsics.checkNotNullParameter(mdmTrustRules, "mdmTrustRules");
        Intrinsics.checkNotNullParameter(accessibilityThreatRules, "accessibilityThreatRules");
        this.version = version;
        this.dangerousPermissions = dangerousPermissions;
        this.trustedInstallers = trustedInstallers;
        this.blockedSignatures = blockedSignatures;
        this.whitelistedSignatures = whitelistedSignatures;
        this.riskThresholds = riskThresholds;
        this.scanRules = scanRules;
        this.whitelistedPackages = whitelistedPackages;
        this.blockedPackages = blockedPackages;
        this.mdmTrustRules = mdmTrustRules;
        this.accessibilityThreatRules = accessibilityThreatRules;
    }

    public /* synthetic */ ScanConfiguration(String str, Map map, Set set, Set set2, Set set3, RiskThresholds riskThresholds, ScanRules scanRules, Set set4, Set set5, MdmTrustRules mdmTrustRules, AccessibilityThreatRules accessibilityThreatRules, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "1.0.0" : str, (i10 & 2) != 0 ? MapsKt.emptyMap() : map, (i10 & 4) != 0 ? SetsKt.emptySet() : set, (i10 & 8) != 0 ? SetsKt.emptySet() : set2, (i10 & 16) != 0 ? SetsKt.emptySet() : set3, (i10 & 32) != 0 ? new RiskThresholds(0, 0, 0, 7, null) : riskThresholds, (i10 & 64) != 0 ? new ScanRules(0, null, false, false, false, 31, null) : scanRules, (i10 & 128) != 0 ? SetsKt.emptySet() : set4, (i10 & 256) != 0 ? SetsKt.emptySet() : set5, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new MdmTrustRules(false, false, false, false, false, 0, null, 127, null) : mdmTrustRules, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? new AccessibilityThreatRules(false, false, false, 0, null, null, null, null, null, 511, null) : accessibilityThreatRules);
    }
}
