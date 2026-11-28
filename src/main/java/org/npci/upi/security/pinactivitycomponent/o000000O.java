package org.npci.upi.security.pinactivitycomponent;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o000000O {
    public final Context OooO00o;
    public o0OOO0o OooO0O0;

    public o000000O(Context context) {
        this.OooO00o = context;
        try {
            this.OooO0O0 = new o0OOO0o(context);
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
        }
    }

    public final String OooO() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getNetworkOperatorName();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final JSONObject OooO00o(Location location, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Latitude", location.getLatitude());
            jSONObject.put("Longitude", location.getLongitude());
            jSONObject.put("Provider", str);
            return jSONObject;
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            try {
                jSONObject.put("Latitude", "");
                jSONObject.put("Longitude", "");
                jSONObject.put("Provider", "");
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public final String OooO0Oo() {
        try {
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            int size = list.size();
            String hostAddress = "";
            int i10 = 0;
            while (i10 < size) {
                try {
                    Object obj = list.get(i10);
                    i10++;
                    ArrayList list2 = Collections.list(((NetworkInterface) obj).getInetAddresses());
                    int size2 = list2.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj2 = list2.get(i11);
                        i11++;
                        InetAddress inetAddress = (InetAddress) obj2;
                        if (!inetAddress.isLoopbackAddress()) {
                            hostAddress = inetAddress.getHostAddress();
                            if (hostAddress.indexOf(58) < 0) {
                                return hostAddress;
                            }
                        }
                    }
                } catch (Exception unused) {
                    return hostAddress;
                }
            }
            return "";
        } catch (Exception unused2) {
            return "";
        }
    }

    public final JSONObject OooO0o() {
        Location lastKnownLocation;
        Context context = this.OooO00o;
        if (context == null) {
            return null;
        }
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        List<String> allProviders = locationManager.getAllProviders();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Latitude", "");
            jSONObject.put("Longitude", "");
            jSONObject.put("Provider", "");
        } catch (JSONException e10) {
            o000Oo0.OooO00o(e10);
        }
        if (!this.OooO0O0.OooO00o(this.OooO00o).booleanValue()) {
            return jSONObject;
        }
        try {
            for (int size = allProviders.size() - 1; size >= 0; size--) {
                if (allProviders.get(size).equals("network") && (lastKnownLocation = locationManager.getLastKnownLocation(allProviders.get(size))) != null) {
                    return OooO00o(lastKnownLocation, allProviders.get(size));
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return jSONObject;
        }
    }

    public final Locale OooO0o0() {
        return this.OooO00o.getResources().getConfiguration().locale;
    }

    public final String OooO0oO() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getNetworkCountryIso();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String OooO0oo() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getNetworkOperator();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Integer OooOO0() {
        try {
            Context context = this.OooO00o;
            return Integer.valueOf(context != null ? ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getNetworkType() : 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public final String OooOO0O() {
        JSONArray jSONArray;
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            JSONObject jSONObject = null;
            if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
                jSONArray = null;
            } else {
                Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
                jSONArray = new JSONArray();
                if (bondedDevices.size() > 0) {
                    for (BluetoothDevice bluetoothDevice : bondedDevices) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("bluetoothName", bluetoothDevice.getName());
                        jSONObject2.put("bluetoothMacAddress", bluetoothDevice.getAddress());
                        jSONArray.put(jSONObject2);
                        jSONObject = jSONObject2;
                    }
                }
            }
            return jSONObject == null ? "" : jSONArray.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public final String OooOO0o() {
        try {
            Context context = this.OooO00o;
            int phoneType = (context != null ? (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE) : null).getPhoneType();
            if (phoneType == 0) {
                return "NONE";
            }
            if (phoneType == 1) {
                return "GSM";
            }
            if (phoneType != 2) {
                return phoneType != 3 ? "" : "SIP";
            }
            return "CDMA";
        } catch (Exception unused) {
            return "";
        }
    }

    public final String OooOOO() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) this.OooO00o).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SFMiYa.WIDTH, displayMetrics.widthPixels);
            jSONObject.put("height", displayMetrics.heightPixels);
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
        }
        return jSONObject.toString();
    }

    public final String OooOOO0() {
        try {
            return ((WifiManager) this.OooO00o.getSystemService("wifi")).getConnectionInfo().getSSID();
        } catch (Exception unused) {
            return null;
        }
    }

    public final Integer OooOOOO() {
        int phoneCount;
        try {
            phoneCount = ((TelephonyManager) this.OooO00o.getSystemService(HicDZW.KEY_PHONE)).getPhoneCount();
            try {
                return Integer.valueOf(phoneCount);
            } catch (Exception unused) {
                return Integer.valueOf(phoneCount);
            }
        } catch (Exception unused2) {
            phoneCount = 1;
        }
    }

    public final String OooOOOo() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getSimCountryIso();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String OooOOo() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getSimOperatorName();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String OooOOo0() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getSimOperator();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String OooOOoo() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getSimSerialNumber();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Boolean OooOo() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            return Boolean.valueOf(defaultAdapter != null ? defaultAdapter.isEnabled() : false);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public final String OooOo0() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getDeviceId();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String OooOo00() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return String.valueOf(((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getSimState());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final long OooOo0O() {
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Exception unused) {
            return -1L;
        }
    }

    public final String OooOo0o() {
        try {
            return ((WifiManager) this.OooO00o.getSystemService("wifi")).getConnectionInfo().getMacAddress();
        } catch (Exception unused) {
            return null;
        }
    }

    public final Boolean OooOoO() {
        try {
            Context context = this.OooO00o;
            return Boolean.valueOf(context != null ? ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).isNetworkRoaming() : false);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public final Boolean OooOoO0() {
        try {
            return Boolean.valueOf(Settings.Secure.getInt(this.OooO00o.getContentResolver(), "data_roaming") == 1);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public final Boolean OooOoOO() {
        try {
            return Boolean.valueOf(this.OooO00o.getPackageManager().hasSystemFeature("android.hardware.nfc"));
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public final Boolean OooOoo0() {
        try {
            Context context = this.OooO00o;
            return Boolean.valueOf(context != null ? ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).isSmsCapable() : false);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public String OooO0O0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PayUtility.PLATFORM, "ANDROID");
            String str = Build.MODEL;
            jSONObject.put("deviceModel", str);
            String str2 = Build.VERSION.RELEASE;
            jSONObject.put("os", str2);
            jSONObject.put("osName", Build.VERSION.SDK_INT);
            jSONObject.put("locale", OooO0o0());
            jSONObject.put("timeZone", TimeZone.getDefault().getID());
            jSONObject.put("advertisingId", "");
            jSONObject.put("screenResolution", OooOOO());
            StringBuilder sb2 = new StringBuilder();
            String str3 = Build.MANUFACTURER;
            sb2.append(str3);
            sb2.append(" ");
            sb2.append(str);
            jSONObject.put(PayUtility.DEVICE_NAME, sb2.toString());
            jSONObject.put("ipAddress", OooO0Oo());
            jSONObject.put("latitude", OooO0o().get("Latitude"));
            jSONObject.put("longitude", OooO0o().get("Longitude"));
            jSONObject.put("deviceId", OooO0OO());
            jSONObject.put("subscriberId", OooOo0());
            jSONObject.put("imie", OooOo0());
            jSONObject.put("networkCountryISO", OooO0oO());
            jSONObject.put("networkOperator", OooO0oo());
            jSONObject.put("networkOperatorName", OooO());
            jSONObject.put("networkType", OooOO0());
            jSONObject.put("phoneCount", OooOOOO());
            jSONObject.put("phoneType", OooOO0o());
            jSONObject.put("simCountryISO", OooOOOo());
            jSONObject.put("simOperator", OooOOo0());
            jSONObject.put("simOperatorName", OooOOo());
            jSONObject.put("simSerialNumber", OooOOoo());
            jSONObject.put("simState", OooOo00());
            jSONObject.put("isNetworkRoaming", OooOoO());
            jSONObject.put("isSmsCapable", OooOoo0());
            jSONObject.put("isNfcCapable", OooOoOO());
            jSONObject.put("wifiMacAddress", OooOo0o());
            jSONObject.put("bssid", OooO00o());
            jSONObject.put("ssid", OooOOO0());
            jSONObject.put("bondedDevice", OooOO0O());
            jSONObject.put(gVZkz.DnfbKLBPwYF, OooOo());
            jSONObject.put("fingerprint", Build.FINGERPRINT);
            jSONObject.put("hardware", Build.HARDWARE);
            jSONObject.put("id", Build.ID);
            jSONObject.put(SFMiYa.KEY_MANUFACTURER, str3);
            jSONObject.put("product", Build.PRODUCT);
            jSONObject.put("radio", Build.RADIO);
            jSONObject.put("serial", Build.SERIAL);
            jSONObject.put(PaytmDbTables$ContactLogColumns.USER, Build.USER);
            jSONObject.put("version", str2);
            jSONObject.put("securityPatch", Build.VERSION.SECURITY_PATCH);
            jSONObject.put("androidID", Settings.Secure.getString(this.OooO00o.getContentResolver(), "android_id"));
            jSONObject.put("isDataRoaming", OooOoO0());
            jSONObject.put("autoTime", Settings.Global.getString(this.OooO00o.getContentResolver(), "auto_time") == "1");
            jSONObject.put("autoTimeZone", Settings.Global.getString(this.OooO00o.getContentResolver(), "auto_time_zone") == "1");
            jSONObject.put("developmentSettingsEnabled", Settings.Secure.getString(this.OooO00o.getContentResolver(), "development_settings_enabled") == "1");
            jSONObject.put("httpProxy", Settings.System.getString(this.OooO00o.getContentResolver(), "http_proxy"));
            jSONObject.put("networkPreference", Settings.System.getString(this.OooO00o.getContentResolver(), "network_preference"));
            jSONObject.put("usbMassStorageEnabled", Settings.Secure.getString(this.OooO00o.getContentResolver(), "usb_mass_storage_enabled") == "1");
            jSONObject.put("is24HoursFormat", DateFormat.is24HourFormat(this.OooO00o));
            jSONObject.put("isSafeMode", this.OooO00o.getPackageManager().isSafeMode());
            jSONObject.put("systemAvailableFeature", this.OooO00o.getPackageManager().getSystemAvailableFeatures());
            jSONObject.put("totalBytes", OooOo0O());
        } catch (JSONException e10) {
            o000Oo0.OooO00o(e10);
        }
        return String.valueOf(jSONObject);
    }

    public final String OooO0OO() {
        try {
            Context context = this.OooO00o;
            if (context != null) {
                return Settings.Secure.getString(context.getApplicationContext().getContentResolver(), jGfEYZZVjlBl.edxXcOzCEF);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String OooO00o() {
        try {
            return ((WifiManager) this.OooO00o.getSystemService("wifi")).getConnectionInfo().getBSSID();
        } catch (Exception unused) {
            return null;
        }
    }
}
