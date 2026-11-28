package p021ai.protectt.app.security.attestation;

import android.widget.Toast;
import easypay.manager.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateParsingException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encodable;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Primitive;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Sequence;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1SequenceParser;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1TaggedObject;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AuthorizationList {
    public static final int HW_AUTH_BIOMETRIC = 2;
    public static final int HW_AUTH_PASSWORD = 1;
    private static final int KEYMASTER_TAG_TYPE_MASK = 268435455;
    public static final int KM_ALGORITHM_3DES = 33;
    public static final int KM_ALGORITHM_AES = 32;
    public static final int KM_ALGORITHM_EC = 3;
    public static final int KM_ALGORITHM_HMAC = 128;
    public static final int KM_ALGORITHM_RSA = 1;
    private static final int KM_BOOL = 1879048192;
    private static final int KM_BYTES = -1879048192;
    private static final int KM_DATE = 1610612736;
    public static final int KM_DIGEST_NONE = 0;
    public static final int KM_DIGEST_SHA_2_224 = 3;
    public static final int KM_DIGEST_SHA_2_256 = 4;
    public static final int KM_DIGEST_SHA_2_384 = 5;
    public static final int KM_DIGEST_SHA_2_512 = 6;
    public static final int KM_EC_CURVE_25519 = 4;
    public static final int KM_EC_CURVE_P224 = 0;
    public static final int KM_EC_CURVE_P256 = 1;
    public static final int KM_EC_CURVE_P384 = 2;
    public static final int KM_EC_CURVE_P521 = 3;
    private static final int KM_ENUM = 268435456;
    private static final int KM_ENUM_REP = 536870912;
    public static final int KM_ORIGIN_GENERATED = 0;
    public static final int KM_ORIGIN_IMPORTED = 2;
    public static final int KM_ORIGIN_SECURELY_IMPORTED = 4;
    public static final int KM_ORIGIN_UNKNOWN = 3;
    public static final int KM_PAD_NONE = 1;
    public static final int KM_PAD_PKCS7 = 64;
    public static final int KM_PAD_RSA_OAEP = 2;
    public static final int KM_PAD_RSA_PKCS1_1_5_ENCRYPT = 4;
    public static final int KM_PAD_RSA_PKCS1_1_5_SIGN = 5;
    public static final int KM_PAD_RSA_PSS = 3;
    public static final int KM_PURPOSE_DECRYPT = 1;
    public static final int KM_PURPOSE_ENCRYPT = 0;
    public static final int KM_PURPOSE_SIGN = 2;
    public static final int KM_PURPOSE_VERIFY = 3;
    public static final int KM_PURPOSE_WRAP = 5;
    private static final int KM_TAG_ACTIVE_DATETIME = 1610613136;
    private static final int KM_TAG_ALGORITHM = 268435458;
    private static final int KM_TAG_ALLOW_WHILE_ON_BODY = 1879048698;
    private static final int KM_TAG_ALL_APPLICATIONS = 1879048792;
    private static final int KM_TAG_APPLICATION_ID = -1879047591;
    private static final int KM_TAG_ATTESTATION_APPLICATION_ID = -1879047483;
    private static final int KM_TAG_ATTESTATION_ID_BRAND = -1879047482;
    private static final int KM_TAG_ATTESTATION_ID_DEVICE = -1879047481;
    private static final int KM_TAG_ATTESTATION_ID_IMEI = -1879047478;
    private static final int KM_TAG_ATTESTATION_ID_MANUFACTURER = -1879047476;
    private static final int KM_TAG_ATTESTATION_ID_MEID = -1879047477;
    private static final int KM_TAG_ATTESTATION_ID_MODEL = -1879047475;
    private static final int KM_TAG_ATTESTATION_ID_PRODUCT = -1879047480;
    private static final int KM_TAG_ATTESTATION_ID_SECOND_IMEI = -1879047469;
    private static final int KM_TAG_ATTESTATION_ID_SERIAL = -1879047479;
    private static final int KM_TAG_AUTH_TIMEOUT = 805306873;
    private static final int KM_TAG_BOOT_PATCHLEVEL = 805307087;
    private static final int KM_TAG_CREATION_DATETIME = 1610613437;
    private static final int KM_TAG_DEVICE_UNIQUE_ATTESTATION = 1879048912;
    private static final int KM_TAG_DIGEST = 536870917;
    private static final int KM_TAG_EARLY_BOOT_ONLY = 1879048497;
    private static final int KM_TAG_EC_CURVE = 268435466;
    private static final int KM_TAG_IDENTITY_CREDENTIAL_KEY = 1879048913;
    private static final int KM_TAG_KEY_SIZE = 805306371;
    private static final int KM_TAG_MODULE_HASH = -1879047468;
    private static final int KM_TAG_NO_AUTH_REQUIRED = 1879048695;
    private static final int KM_TAG_ORIGIN = 268436158;
    private static final int KM_TAG_ORIGINATION_EXPIRE_DATETIME = 1610613137;
    private static final int KM_TAG_OS_PATCHLEVEL = 805307074;
    private static final int KM_TAG_OS_VERSION = 805307073;
    private static final int KM_TAG_PADDING = 536870918;
    private static final int KM_TAG_PURPOSE = 536870913;
    private static final int KM_TAG_ROLLBACK_RESISTANCE = 1879048495;
    private static final int KM_TAG_ROLLBACK_RESISTANT = 1879048895;
    private static final int KM_TAG_ROOT_OF_TRUST = -1879047488;
    private static final int KM_TAG_RSA_OAEP_MGF_DIGEST = 536871115;
    private static final int KM_TAG_RSA_PUBLIC_EXPONENT = 1342177480;
    private static final int KM_TAG_TRUSTED_CONFIRMATION_REQUIRED = 1879048700;
    private static final int KM_TAG_TRUSTED_USER_PRESENCE_REQUIRED = 1879048699;
    private static final int KM_TAG_UNLOCKED_DEVICE_REQUIRED = 1879048701;
    private static final int KM_TAG_USAGE_COUNT_LIMIT = 805306773;
    private static final int KM_TAG_USAGE_EXPIRE_DATETIME = 1610613138;
    private static final int KM_TAG_USER_AUTH_TYPE = 268435960;
    private static final int KM_TAG_VENDOR_PATCHLEVEL = 805307086;
    private static final int KM_UINT = 805306368;
    private static final int KM_ULONG = 1342177280;
    private static Integer bootPatchLevel;
    private static final Map<Integer, String> digestMap;
    private static Integer osVersion;
    private static final Map<Integer, String> paddingMap = SFMiYa.eszJ2B0a(new Map.Entry[]{VVpVRy.eszJ2B0a(1, "NONE"), VVpVRy.eszJ2B0a(2, "OAEP"), VVpVRy.eszJ2B0a(3, "PSS"), VVpVRy.eszJ2B0a(4, "PKCS1 ENCRYPT"), VVpVRy.eszJ2B0a(5, "PKCS1 SIGN"), VVpVRy.eszJ2B0a(64, "PKCS7")});
    private static final Map<Integer, String> purposeMap;
    private static Integer vendorPatchLevel;
    private String TAG = "AuthorizationList";
    private Date activeDateTime;
    private Integer algorithm;
    private Boolean allApplications;
    private Boolean allowWhileOnBody;
    private byte[] applicationId;
    private AttestationApplicationId attestationApplicationId;
    private Integer authTimeout;
    private String brand;
    private Boolean confirmationRequired;
    private Date creationDateTime;
    private String device;
    private Boolean deviceUniqueAttestation;
    private Set<Integer> digests;
    private Boolean earlyBootOnly;
    private Integer ecCurve;
    private Boolean identityCredentialKey;
    private String imei;
    private Integer keySize;
    private String manufacturer;
    private String meid;
    private Set<Integer> mgfDigests;
    private String model;
    private byte[] moduleHash;
    private Boolean noAuthRequired;
    private Integer origin;
    private Date originationExpireDateTime;
    private Integer osPatchLevel;
    private Set<Integer> paddingModes;
    private String product;
    private Set<Integer> purposes;
    private Boolean rollbackResistance;
    private Boolean rollbackResistant;
    private RootOfTrust rootOfTrust;
    private Long rsaPublicExponent;
    private String secondImei;
    private String serialNumber;
    private Boolean unlockedDeviceRequired;
    private Integer usageCountLimit;
    private Date usageExpireDateTime;
    private Integer userAuthType;
    private Boolean userPresenceRequired;

    static {
        HashMap map = new HashMap();
        map.put(0, "NONE");
        map.put(3, "SHA224");
        map.put(4, "SHA256");
        map.put(5, "SHA384");
        map.put(6, "SHA512");
        digestMap = Collections.unmodifiableMap(map);
        purposeMap = SFMiYa.eszJ2B0a(new Map.Entry[]{VVpVRy.eszJ2B0a(1, "DECRYPT"), VVpVRy.eszJ2B0a(0, "ENCRYPT"), VVpVRy.eszJ2B0a(2, "SIGN"), VVpVRy.eszJ2B0a(3, "VERIFY"), VVpVRy.eszJ2B0a(5, "WRAP")});
    }

    public AuthorizationList(ASN1Encodable aSN1Encodable) throws CertificateParsingException {
        if (!(aSN1Encodable instanceof ASN1Sequence)) {
            throw new CertificateParsingException("Expected sequence for authorization list, found ".concat(aSN1Encodable.getClass().getName()));
        }
        ASN1SequenceParser rVar = ((ASN1Sequence) aSN1Encodable).parser();
        for (ASN1TaggedObject asn1TaggedObject = parseAsn1TaggedObject(rVar); asn1TaggedObject != null; asn1TaggedObject = parseAsn1TaggedObject(rVar)) {
            int tagNo = asn1TaggedObject.getTagNo();
            ASN1Primitive aSN1Primitive = getobjectASN1(asn1TaggedObject);
            ASN1Primitive baseObjectASN1 = getBaseObjectASN1(asn1TaggedObject);
            if (aSN1Primitive == null) {
                if (baseObjectASN1 == null) {
                    AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
                    if (companion.getCurrentActivity() != null) {
                        companion.getCurrentActivity().runOnUiThread(new Runnable() { // from class: ai.protectt.app.security.attestation.VI3TfJlk
                            @Override // java.lang.Runnable
                            public final void run() {
                                AuthorizationList.eszJ2B0a();
                            }
                        });
                    }
                    aSN1Primitive = null;
                } else {
                    aSN1Primitive = baseObjectASN1;
                }
            }
            if (tagNo == 1) {
                this.purposes = Asn1Utils.getIntegersFromAsn1Set(aSN1Primitive);
            } else if (tagNo == 2) {
                this.algorithm = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
            } else if (tagNo == 3) {
                this.keySize = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
            } else if (tagNo == 5) {
                this.digests = Asn1Utils.getIntegersFromAsn1Set(aSN1Primitive);
            } else if (tagNo == 6) {
                this.paddingModes = Asn1Utils.getIntegersFromAsn1Set(aSN1Primitive);
            } else if (tagNo == 600) {
                this.allApplications = Boolean.TRUE;
            } else if (tagNo == 601) {
                this.applicationId = Asn1Utils.getByteArrayFromAsn1(aSN1Primitive);
            } else if (tagNo == 723) {
                this.secondImei = getStringFromAsn1Value(aSN1Primitive);
            } else if (tagNo == 724) {
                this.moduleHash = Asn1Utils.getByteArrayFromAsn1(aSN1Primitive);
            } else if (tagNo == 10) {
                this.ecCurve = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
            } else if (tagNo == 200) {
                this.rsaPublicExponent = Asn1Utils.getLongFromAsn1(aSN1Primitive);
            } else if (tagNo == 203) {
                this.mgfDigests = Asn1Utils.getIntegersFromAsn1Set(aSN1Primitive);
            } else if (tagNo == 303) {
                this.rollbackResistance = Boolean.TRUE;
            } else if (tagNo == 305) {
                this.earlyBootOnly = Boolean.TRUE;
            } else if (tagNo != 405) {
                switch (tagNo) {
                    case 400:
                        this.activeDateTime = Asn1Utils.getDateFromAsn1(aSN1Primitive);
                        break;
                    case 401:
                        this.originationExpireDateTime = Asn1Utils.getDateFromAsn1(aSN1Primitive);
                        break;
                    case 402:
                        this.usageExpireDateTime = Asn1Utils.getDateFromAsn1(aSN1Primitive);
                        break;
                    default:
                        switch (tagNo) {
                            case 503:
                                this.noAuthRequired = Boolean.TRUE;
                                break;
                            case 504:
                                this.userAuthType = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
                                break;
                            case SFMiYa.ERROR_CODE_505 /* 505 */:
                                this.authTimeout = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
                                break;
                            case 506:
                                this.allowWhileOnBody = Boolean.TRUE;
                                break;
                            case 507:
                                this.userPresenceRequired = Boolean.TRUE;
                                break;
                            case 508:
                                this.confirmationRequired = Boolean.TRUE;
                                break;
                            case 509:
                                this.unlockedDeviceRequired = Boolean.TRUE;
                                break;
                            default:
                                switch (tagNo) {
                                    case 701:
                                        this.creationDateTime = Asn1Utils.getDateFromAsn1(aSN1Primitive);
                                        break;
                                    case 702:
                                        this.origin = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
                                        break;
                                    case 703:
                                        this.rollbackResistant = Boolean.TRUE;
                                        break;
                                    case 704:
                                        try {
                                            this.rootOfTrust = new RootOfTrust(aSN1Primitive);
                                        } catch (CertificateParsingException e10) {
                                            e10.toString();
                                            this.rootOfTrust = null;
                                        }
                                        break;
                                    case 705:
                                        osVersion = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
                                        break;
                                    case 706:
                                        this.osPatchLevel = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
                                        break;
                                    default:
                                        switch (tagNo) {
                                            case 709:
                                                this.attestationApplicationId = new AttestationApplicationId(Asn1Utils.getAsn1EncodableFromBytes(Asn1Utils.getByteArrayFromAsn1(aSN1Primitive)));
                                                break;
                                            case 710:
                                                this.brand = getStringFromAsn1Value(aSN1Primitive);
                                                break;
                                            case 711:
                                                this.device = getStringFromAsn1Value(aSN1Primitive);
                                                break;
                                            case 712:
                                                this.product = getStringFromAsn1Value(aSN1Primitive);
                                                break;
                                            case 713:
                                                this.serialNumber = getStringFromAsn1Value(aSN1Primitive);
                                                break;
                                            case 714:
                                                this.imei = getStringFromAsn1Value(aSN1Primitive);
                                                break;
                                            case 715:
                                                this.meid = getStringFromAsn1Value(aSN1Primitive);
                                                break;
                                            case 716:
                                                this.manufacturer = getStringFromAsn1Value(aSN1Primitive);
                                                break;
                                            case 717:
                                                this.model = getStringFromAsn1Value(aSN1Primitive);
                                                break;
                                            case 718:
                                                vendorPatchLevel = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
                                                break;
                                            case 719:
                                                bootPatchLevel = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
                                                break;
                                            case 720:
                                                this.deviceUniqueAttestation = Boolean.TRUE;
                                                break;
                                            case 721:
                                                this.identityCredentialKey = Boolean.TRUE;
                                                break;
                                            default:
                                                LogUtil.INSTANCE.getClass();
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                this.usageCountLimit = Integer.valueOf(Asn1Utils.getIntegerFromAsn1(aSN1Primitive));
            }
        }
    }

    public static String algorithmToString(int i10) {
        if (i10 == 1) {
            return "RSA";
        }
        if (i10 == 3) {
            return "ECDSA";
        }
        if (i10 == 128) {
            return "HMAC";
        }
        if (i10 == 32) {
            return Constants.ALGTHM_TYPE_AES;
        }
        if (i10 == 33) {
            return "3DES";
        }
        return "Unknown (" + i10 + ")";
    }

    public static String digestToString(int i10) {
        return digestMap.getOrDefault(Integer.valueOf(i10), SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN);
    }

    public static String digestsToString(Set<Integer> set) {
        return joinStrings((Collection) set.stream().map(new Function() { // from class: ai.protectt.app.security.attestation.NUIvmoc
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AuthorizationList.digestMap.getOrDefault((Integer) obj, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN);
            }
        }).collect(Collectors.toList()));
    }

    public static String ecCurveAsString(Integer num) {
        if (num == null) {
            return "NULL";
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return "secp224r1";
        }
        if (iIntValue == 1) {
            return "secp256r1";
        }
        if (iIntValue == 2) {
            return "secp384r1";
        }
        if (iIntValue == 3) {
            return "secp521r1";
        }
        if (iIntValue == 4) {
            return "CURVE_25519";
        }
        return "unknown (" + num + ")";
    }

    public static /* synthetic */ void eszJ2B0a() {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Toast.makeText(NVYHbAY.yDLVZ(), "ASN1Primitive Obj Failed", 0).show();
    }

    public static String formatDate(Date date) {
        return DateFormat.getDateTimeInstance().format(date);
    }

    public static Integer getBootPatchLevel() {
        return bootPatchLevel;
    }

    public static Integer getOsVersion() {
        return osVersion;
    }

    private String getStringFromAsn1Value(ASN1Primitive aSN1Primitive) throws CertificateParsingException {
        try {
            return Asn1Utils.getStringFromAsn1OctetStreamAssumingUTF8(aSN1Primitive);
        } catch (UnsupportedEncodingException e10) {
            throw new CertificateParsingException("Error parsing ASN.1 value", e10);
        }
    }

    public static Integer getVendorPatchLevel() {
        return vendorPatchLevel;
    }

    private static String joinStrings(Collection<String> collection) {
        return "[" + U080F.eszJ2B0a(", ", collection) + "]";
    }

    public static String originToString(int i10) {
        if (i10 == 0) {
            return "Generated";
        }
        if (i10 == 2) {
            return "Imported";
        }
        if (i10 == 3) {
            return "Unknown (KM0)";
        }
        if (i10 == 4) {
            return "Securely Imported";
        }
        return "Unknown (" + i10 + ")";
    }

    public static String paddingModeToString(int i10) {
        return paddingMap.getOrDefault(Integer.valueOf(i10), SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN);
    }

    public static String paddingModesToString(Set<Integer> set) {
        return joinStrings((Collection) set.stream().map(new Function() { // from class: ai.protectt.app.security.attestation.Gyx10a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AuthorizationList.paddingMap.getOrDefault((Integer) obj, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN);
            }
        }).collect(Collectors.toList()));
    }

    private static ASN1Encodable parseAsn1Encodable(ASN1SequenceParser aSN1SequenceParser) throws CertificateParsingException {
        try {
            return aSN1SequenceParser.readObject();
        } catch (IOException e10) {
            throw new CertificateParsingException("Failed to parse ASN1 sequence", e10);
        }
    }

    private static ASN1TaggedObject parseAsn1TaggedObject(ASN1SequenceParser aSN1SequenceParser) throws CertificateParsingException {
        ASN1Encodable asn1Encodable = parseAsn1Encodable(aSN1SequenceParser);
        if (asn1Encodable == null || (asn1Encodable instanceof ASN1TaggedObject)) {
            return (ASN1TaggedObject) asn1Encodable;
        }
        throw new CertificateParsingException("Expected tagged object, found ".concat(asn1Encodable.getClass().getName()));
    }

    public static String purposesToString(Set<Integer> set) {
        return joinStrings((Collection) set.stream().map(new Function() { // from class: ai.protectt.app.security.attestation.O5Z56VT6
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AuthorizationList.purposeMap.getOrDefault((Integer) obj, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN);
            }
        }).collect(Collectors.toList()));
    }

    private static String toHexLower(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            sb2.append(Character.forDigit((b10 >> 4) & 15, 16));
            sb2.append(Character.forDigit(b10 & 15, 16));
        }
        return sb2.toString();
    }

    public static String userAuthTypeToString(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 2) != 0) {
            arrayList.add("Biometric");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("Password");
        }
        return joinStrings(arrayList);
    }

    public Date getActiveDateTime() {
        return this.activeDateTime;
    }

    public Integer getAlgorithm() {
        return this.algorithm;
    }

    public Boolean getAllApplications() {
        return this.allApplications;
    }

    public Boolean getAllowWhileOnBody() {
        return this.allowWhileOnBody;
    }

    public byte[] getApplicationId() {
        return this.applicationId;
    }

    public AttestationApplicationId getAttestationApplicationId() {
        return this.attestationApplicationId;
    }

    public Integer getAuthTimeout() {
        return this.authTimeout;
    }

    public ASN1Primitive getBaseObjectASN1(ASN1TaggedObject aSN1TaggedObject) {
        try {
            return (ASN1Primitive) ASN1TaggedObject.class.getMethod("getBaseObject", null).invoke(aSN1TaggedObject, null);
        } catch (IllegalAccessException e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
            return null;
        } catch (NoSuchMethodException e11) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            e11.toString();
            logUtil2.getClass();
            return null;
        } catch (InvocationTargetException e12) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            e12.toString();
            logUtil3.getClass();
            return null;
        }
    }

    public String getBrand() {
        return this.brand;
    }

    public Boolean getConfirmationRequired() {
        return this.confirmationRequired;
    }

    public Date getCreationDateTime() {
        return this.creationDateTime;
    }

    public String getDevice() {
        return this.device;
    }

    public Boolean getDeviceUniqueAttestation() {
        return this.deviceUniqueAttestation;
    }

    public Set<Integer> getDigests() {
        return this.digests;
    }

    public Boolean getEarlyBootOnly() {
        return this.earlyBootOnly;
    }

    public Integer getEcCurve() {
        return this.ecCurve;
    }

    public Boolean getIdentityCredentialKey() {
        return this.identityCredentialKey;
    }

    public String getImei() {
        return this.imei;
    }

    public Integer getKeySize() {
        return this.keySize;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getMeid() {
        return this.meid;
    }

    public Set<Integer> getMgfDigests() {
        return this.mgfDigests;
    }

    public String getModel() {
        return this.model;
    }

    public byte[] getModuleHash() {
        return this.moduleHash;
    }

    public Boolean getNoAuthRequired() {
        return this.noAuthRequired;
    }

    public Integer getOrigin() {
        return this.origin;
    }

    public Date getOriginationExpireDateTime() {
        return this.originationExpireDateTime;
    }

    public Integer getOsPatchLevel() {
        return this.osPatchLevel;
    }

    public Set<Integer> getPaddingModes() {
        return this.paddingModes;
    }

    public Set<String> getPaddingModesAsStrings() throws CertificateParsingException {
        if (this.paddingModes == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        Iterator<Integer> it2 = this.paddingModes.iterator();
        while (it2.hasNext()) {
            int iIntValue = it2.next().intValue();
            if (iIntValue == 64) {
                hashSet.add("PKCS7Padding");
            } else if (iIntValue == 1) {
                hashSet.add("NoPadding");
            } else if (iIntValue == 2) {
                hashSet.add("OAEPPadding");
            } else if (iIntValue == 3) {
                hashSet.add("PSS");
            } else if (iIntValue == 4) {
                hashSet.add("PKCS1Padding");
            } else {
                if (iIntValue != 5) {
                    throw new CertificateParsingException("Invalid padding mode " + iIntValue);
                }
                hashSet.add("PKCS1");
            }
        }
        return MY3jR.eszJ2B0a(hashSet);
    }

    public String getProduct() {
        return this.product;
    }

    public Set<Integer> getPurposes() {
        return this.purposes;
    }

    public Boolean getRollbackResistance() {
        return this.rollbackResistance;
    }

    public Boolean getRollbackResistant() {
        return this.rollbackResistant;
    }

    public RootOfTrust getRootOfTrust() {
        return this.rootOfTrust;
    }

    public Long getRsaPublicExponent() {
        return this.rsaPublicExponent;
    }

    public String getSecondImei() {
        return this.secondImei;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public Boolean getUnlockedDeviceRequired() {
        return this.unlockedDeviceRequired;
    }

    public Integer getUsageCountLimit() {
        return this.usageCountLimit;
    }

    public Date getUsageExpireDateTime() {
        return this.usageExpireDateTime;
    }

    public Integer getUserAuthType() {
        return this.userAuthType;
    }

    public Boolean getUserPresenceRequired() {
        return this.userPresenceRequired;
    }

    public ASN1Primitive getobjectASN1(ASN1TaggedObject aSN1TaggedObject) {
        try {
            return (ASN1Primitive) ASN1TaggedObject.class.getMethod("getObject", null).invoke(aSN1TaggedObject, null);
        } catch (IllegalAccessException e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
            return null;
        } catch (NoSuchMethodException e11) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            e11.toString();
            logUtil2.getClass();
            return null;
        } catch (InvocationTargetException e12) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            e12.toString();
            logUtil3.getClass();
            return null;
        }
    }

    public Boolean isAllApplications() {
        return this.allApplications;
    }

    public Boolean isAllowWhileOnBody() {
        return this.allowWhileOnBody;
    }

    public Boolean isConfirmationRequired() {
        return this.confirmationRequired;
    }

    public Boolean isNoAuthRequired() {
        return this.noAuthRequired;
    }

    public Boolean isRollbackResistance() {
        return this.rollbackResistance;
    }

    public Boolean isRollbackResistant() {
        return this.rollbackResistant;
    }

    public Boolean isUserPresenceRequired() {
        return this.userPresenceRequired;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.algorithm != null) {
            sb2.append("\nAlgorithm: ");
            sb2.append(algorithmToString(this.algorithm.intValue()));
        }
        if (this.keySize != null) {
            sb2.append("\nKeySize: ");
            sb2.append(this.keySize);
        }
        Set<Integer> set = this.purposes;
        if (set != null && !set.isEmpty()) {
            sb2.append("\nPurposes: ");
            sb2.append(purposesToString(this.purposes));
        }
        Set<Integer> set2 = this.digests;
        if (set2 != null && !set2.isEmpty()) {
            sb2.append("\nDigests: ");
            sb2.append(digestsToString(this.digests));
        }
        Set<Integer> set3 = this.paddingModes;
        if (set3 != null && !set3.isEmpty()) {
            sb2.append("\nPadding modes: ");
            sb2.append(paddingModesToString(this.paddingModes));
        }
        if (this.ecCurve != null) {
            sb2.append("\nEC Curve: ");
            sb2.append(ecCurveAsString(this.ecCurve));
        }
        if (this.rsaPublicExponent != null) {
            sb2.append("\nRSA exponent: ");
            sb2.append(this.rsaPublicExponent);
        }
        Set<Integer> set4 = this.mgfDigests;
        if (set4 != null && !set4.isEmpty()) {
            sb2.append("\nRsa Oaep Mgf Digest: ");
            sb2.append(digestsToString(this.mgfDigests));
        }
        if (this.earlyBootOnly != null) {
            sb2.append("\nEarly boot only");
        }
        if (this.activeDateTime != null) {
            sb2.append("\nActive: ");
            sb2.append(formatDate(this.activeDateTime));
        }
        if (this.originationExpireDateTime != null) {
            sb2.append("\nOrigination expire: ");
            sb2.append(formatDate(this.originationExpireDateTime));
        }
        if (this.usageExpireDateTime != null) {
            sb2.append("\nUsage expire: ");
            sb2.append(formatDate(this.usageExpireDateTime));
        }
        if (this.usageCountLimit != null) {
            sb2.append("\nUsage count limit: ");
            sb2.append(this.usageCountLimit);
        }
        if (this.noAuthRequired != null) {
            sb2.append("\nNo Auth Required: true");
        } else if (this.userAuthType != null) {
            sb2.append("\nAuth types: ");
            sb2.append(userAuthTypeToString(this.userAuthType.intValue()));
            if (this.authTimeout != null) {
                sb2.append("\nAuth timeout: ");
                sb2.append(this.authTimeout);
            }
            if (this.allowWhileOnBody != null) {
                sb2.append("\nAllow While On Body: true");
            }
        }
        if (this.allApplications != null) {
            sb2.append("\nAll Applications: true");
        }
        if (this.applicationId != null) {
            sb2.append("\nApplication ID: ");
            sb2.append(new String(this.applicationId, StandardCharsets.UTF_8));
        }
        if (this.creationDateTime != null) {
            sb2.append("\nCreated: ");
            sb2.append(formatDate(this.creationDateTime));
        }
        if (this.origin != null) {
            sb2.append("\nOrigin: ");
            sb2.append(originToString(this.origin.intValue()));
        }
        if (this.rollbackResistant != null) {
            sb2.append("\nRollback resistant: true");
        }
        if (this.rollbackResistance != null) {
            sb2.append("\nRollback resistance: true");
        }
        if (this.rootOfTrust != null) {
            sb2.append("\nRoot of Trust:\n");
            sb2.append(this.rootOfTrust);
        }
        if (osVersion != null) {
            sb2.append("\nOS Version: ");
            sb2.append(osVersion);
        }
        if (this.osPatchLevel != null) {
            sb2.append("\nOS Patchlevel: ");
            sb2.append(this.osPatchLevel);
        }
        if (vendorPatchLevel != null) {
            sb2.append("\nVendor Patchlevel: ");
            sb2.append(vendorPatchLevel);
        }
        if (bootPatchLevel != null) {
            sb2.append("\nBoot Patchlevel: ");
            sb2.append(bootPatchLevel);
        }
        if (this.attestationApplicationId != null) {
            sb2.append("\nAttestation Application Id:\n");
            sb2.append(this.attestationApplicationId);
        }
        if (this.userPresenceRequired != null) {
            sb2.append("\nUser presence required");
        }
        if (this.confirmationRequired != null) {
            sb2.append("\nConfirmation required");
        }
        if (this.unlockedDeviceRequired != null) {
            sb2.append("\nUnlocked Device Required");
        }
        if (this.deviceUniqueAttestation != null) {
            sb2.append("\nDevice unique attestation");
        }
        if (this.identityCredentialKey != null) {
            sb2.append("\nIdentity Credential Key");
        }
        if (this.brand != null) {
            sb2.append("\nBrand: ");
            sb2.append(this.brand);
        }
        if (this.device != null) {
            sb2.append("\nDevice type: ");
            sb2.append(this.device);
        }
        if (this.product != null) {
            sb2.append("\nProduct: ");
            sb2.append(this.product);
        }
        if (this.serialNumber != null) {
            sb2.append("\nSerial: ");
            sb2.append(this.serialNumber);
        }
        if (this.imei != null) {
            sb2.append("\nIMEI: ");
            sb2.append(this.imei);
        }
        if (this.secondImei != null) {
            sb2.append("\nSecond IMEI: ");
            sb2.append(this.secondImei);
        }
        if (this.meid != null) {
            sb2.append("\nMEID: ");
            sb2.append(this.meid);
        }
        if (this.manufacturer != null) {
            sb2.append("\nManufacturer: ");
            sb2.append(this.manufacturer);
        }
        if (this.model != null) {
            sb2.append("\nModel: ");
            sb2.append(this.model);
        }
        if (this.moduleHash != null) {
            sb2.append("\nModule Hash: ");
            sb2.append(toHexLower(this.moduleHash));
        }
        return sb2.toString();
    }
}
