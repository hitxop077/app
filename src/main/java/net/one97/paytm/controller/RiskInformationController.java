package net.one97.paytm.controller;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.common.entity.RiskAnalysis.Contact;
import net.one97.paytm.common.entity.RiskAnalysis.RiskExtendedInfo;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class RiskInformationController {
    public static RiskInformationController eLbhX59K;
    public boolean aXYSYCVY;
    public RiskExtendedInfo eszJ2B0a = new RiskExtendedInfo();

    public static RiskInformationController aXYSYCVY() {
        if (eLbhX59K == null) {
            eLbhX59K = new RiskInformationController();
        }
        return eLbhX59K;
    }

    public boolean dUI84() {
        return this.aXYSYCVY;
    }

    public String eLbhX59K() {
        if (this.eszJ2B0a != null) {
            try {
                return new Gson().toJson(aXYSYCVY().ivfTYNl(), new TypeToken<RiskExtendedInfo>() { // from class: net.one97.paytm.controller.RiskInformationController.1
                }.getType());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void eszJ2B0a() {
        eLbhX59K = null;
        this.eszJ2B0a = null;
    }

    public RiskExtendedInfo ivfTYNl() {
        return this.eszJ2B0a;
    }

    public void oZ7qYn(Context context, String str, String str2, boolean z10, String str3, String str4, String str5) {
        try {
            Contact contactOsx7Pl0E = !TextUtils.isEmpty(str2) ? osx7Pl0E(context, str2) : null;
            RiskExtendedInfo riskExtendedInfoIvfTYNl = aXYSYCVY().ivfTYNl();
            riskExtendedInfoIvfTYNl.setDeviceAccounts(MY3jR.eLbhX59K().aXYSYCVY());
            if (TextUtils.isEmpty(str)) {
                riskExtendedInfoIvfTYNl.setDisplayName(str);
            } else {
                riskExtendedInfoIvfTYNl.setDisplayName(URLEncoder.encode(URLDecoder.decode(str, Constants.PROTOCOL_CHARSET), Constants.PROTOCOL_CHARSET));
            }
            riskExtendedInfoIvfTYNl.setContactCreateTime(contactOsx7Pl0E != null ? contactOsx7Pl0E.getUpdatedTime() : null);
            riskExtendedInfoIvfTYNl.setIsContact(contactOsx7Pl0E == null ? false : contactOsx7Pl0E.isContactExits());
            riskExtendedInfoIvfTYNl.setIsRooted(MY3jR.eLbhX59K().oZ7qYn());
            riskExtendedInfoIvfTYNl.setLci(MY3jR.eLbhX59K().zDWsfFRp());
            riskExtendedInfoIvfTYNl.setLco(MY3jR.eLbhX59K().osx7Pl0E());
            riskExtendedInfoIvfTYNl.setOtpReadFlag(z10);
            ArrayList arrayListDUI84 = MY3jR.eLbhX59K().dUI84();
            ArrayList<String> arrayList = new ArrayList<>();
            if (arrayListDUI84 != null && arrayListDUI84.size() > 0) {
                Iterator it2 = arrayListDUI84.iterator();
                while (it2.hasNext()) {
                    arrayList.add(URLEncoder.encode(URLDecoder.decode((String) it2.next(), Constants.PROTOCOL_CHARSET), Constants.PROTOCOL_CHARSET));
                }
            }
            riskExtendedInfoIvfTYNl.setWifissid(arrayList);
            if (str4 != null) {
                riskExtendedInfoIvfTYNl.setLatitude(str4);
            }
            if (str5 != null) {
                riskExtendedInfoIvfTYNl.setLongitude(str5);
            }
            riskExtendedInfoIvfTYNl.setTranscationType(str3);
            riskExtendedInfoIvfTYNl.setLcic(MY3jR.eLbhX59K().ivfTYNl());
            this.aXYSYCVY = true;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:? A[SYNTHETIC] */
    public final Contact osx7Pl0E(Context context, String str) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_last_updated_timestamp", "data1"}, "data1 LIKE '%' || ?", new String[]{str}, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst() || cursorQuery.getCount() <= 0) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return new Contact(str, false, "0");
                }
                Contact contact = new Contact(str, true, String.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("contact_last_updated_timestamp"))));
                cursorQuery.close();
                return contact;
            } catch (Exception unused) {
                Contact contact2 = new Contact(str, false, "0");
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return contact2;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
        if (cursorQuery != null) {
            throw th2;
        }
        cursorQuery.close();
        throw th2;
    }

    public void rjljd6i(RiskExtendedInfo riskExtendedInfo) {
        this.eszJ2B0a = riskExtendedInfo;
    }

    public String zDWsfFRp() {
        if (this.eszJ2B0a != null) {
            try {
                return "scanType:" + this.eszJ2B0a.getScanType() + "|isContact:" + this.eszJ2B0a.getIsContact() + "|otpReadFlag:" + this.eszJ2B0a.getOtpReadFlag() + "|contactCreateTime:" + this.eszJ2B0a.getContactCreateTime() + "|isRooted:" + this.eszJ2B0a.getIsRooted() + "|displayName:" + this.eszJ2B0a.getDisplayName() + "|mode:" + this.eszJ2B0a.getMode() + "|wifi:" + this.eszJ2B0a.getWifi() + "|mode:" + this.eszJ2B0a.getMode() + "|userLBSLatitude:" + this.eszJ2B0a.getUserLbsLatitude() + "|userLBSLongitude:" + this.eszJ2B0a.getUserLbsLongitude() + "|CHANNEL_ID:" + this.eszJ2B0a.getChannelIDV2() + "|terminalType:" + this.eszJ2B0a.getTerminalType() + "|deviceId:" + this.eszJ2B0a.getDeviceId() + "|appVersion:" + this.eszJ2B0a.getAppVersion() + "|versionCode:" + this.eszJ2B0a.getVersionCode() + "|osType:" + this.eszJ2B0a.getOsType() + "|phoneModel:" + this.eszJ2B0a.getPhoneModel() + "|IMEI:" + this.eszJ2B0a.getIMEI() + "|deviceManufacturer:" + this.eszJ2B0a.getDeviceManufacturer() + "|deviceLanguage:" + this.eszJ2B0a.getDeviceLanguage() + "|timeZone:" + this.eszJ2B0a.getTimeZone() + "|routerMac:" + this.eszJ2B0a.getRouterMac() + "|clientIp:" + this.eszJ2B0a.getClientIp() + "|productCode:" + this.eszJ2B0a.getProductCode() + "|isOfflineMerchant:" + this.eszJ2B0a.getIsOfflineMerchant() + "|isOnlineMerchant:" + this.eszJ2B0a.getIsOnlineMerchant() + "|operationOrigin:" + this.eszJ2B0a.getOperationOrigin() + "|paymentFlow:" + this.eszJ2B0a.getPaymentFlow() + "|operationType:" + this.eszJ2B0a.getOperationType() + "|requestType:" + this.eszJ2B0a.getRequestType() + "|fuzzyDeviceId:" + this.eszJ2B0a.getFuzzyDeviceId() + "|screenResolution:" + this.eszJ2B0a.getScreenResolution() + "|isGalleryScan:" + this.eszJ2B0a.isGalleryScan();
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
