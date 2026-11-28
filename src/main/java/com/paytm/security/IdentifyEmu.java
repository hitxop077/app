package com.paytm.security;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import java.io.File;
import java.io.FileInputStream;
import p136ed.XbU7b;
import p497q7.FtRxP0tp;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class IdentifyEmu {
    public static String[] eszJ2B0a = eszJ2B0a("emu_known_numbers");
    public static String[] aXYSYCVY = eszJ2B0a("emu_known_pipes");
    public static String[] eLbhX59K = eszJ2B0a("known_files");
    public static String[] zDWsfFRp = eszJ2B0a("emu_known_geny_files");
    public static String[] ivfTYNl = eszJ2B0a("emu_known_qemu_drivers");
    public static String[] osx7Pl0E = eszJ2B0a("emu_supported_aibs");
    public static String[] dUI84 = eszJ2B0a("emu_supported_aibs_debug");
    public static String[] oZ7qYn = eszJ2B0a("emu_andy_files");
    public static String[] rjljd6i = eszJ2B0a("emu_nox_files");

    public static boolean aXYSYCVY() {
        if (dUI84.length != 0 && osx7Pl0E.length != 0) {
            String[] strArr = Build.SUPPORTED_ABIS;
            if (strArr.length > 0) {
                String str = strArr[0];
                if (FtRxP0tp.dUI84()) {
                    for (String str2 : dUI84) {
                        if (str.equalsIgnoreCase(str2)) {
                            return false;
                        }
                    }
                    return true;
                }
                for (String str3 : osx7Pl0E) {
                    if (str.equalsIgnoreCase(str3)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean dUI84(Context context) {
        return false;
    }

    public static String eLbhX59K(String str) {
        str.getClass();
        switch (str) {
            case "emu_supported_aibs_debug":
                return "[\"x86\", \"armeabi-v7a\", \"arm64-v8a\",\"x86_64\"]";
            case "emu_known_pipes":
                return "[\"/dev/socket/qemud\", \"/dev/qemu_pipe\"]";
            case "emu_known_numbers":
                return "[\"15555215554\",     \"15555215556\", \"15555215558\", \"15555215560\", \"15555215562\", \"15555215564\", \"15555215566\",     \"15555215568\", \"15555215570\", \"15555215572\", \"15555215574\", \"15555215576\", \"15555215578\",     \"15555215580\", \"15555215582\", \"15555215584\"]";
            case "emu_supported_aibs":
                return "[\"armeabi-v7a\", \"arm64-v8a\"]";
            case "emu_andy_files":
                return "[\"fstab.andy\", \"ueventd.andy.rc\"]";
            case "emu_known_geny_files":
                return "[\"/dev/socket/genyd\", \"/dev/socket/baseband_genyd\"]";
            case "known_files":
                return "[\"/system/lib/libc_malloc_debug_qemu.so\", \"/sys/qemu_trace\", \"/system/bin/qemu-props\"]";
            case "emu_nox_files":
                return "[\"fstab.nox\", \"init.nox.rc\", \"ueventd.nox.rc\"]";
            case "emu_known_qemu_drivers":
                return "[\"goldfish\",\"vbox86\"]";
            default:
                return "";
        }
    }

    public static String[] eszJ2B0a(String str) {
        try {
            String string = XbU7b.zDWsfFRp().getString(str);
            return TextUtils.isEmpty(string) ? new String[0] : uTIfLNK0(string);
        } catch (Exception unused) {
            return uTIfLNK0(eLbhX59K(str));
        }
    }

    public static boolean ivfTYNl(Context context) {
        return Build.BRAND.compareTo(SFMiYa.URL_TYPE_GENERIC) == 0 || Build.DEVICE.compareTo(SFMiYa.URL_TYPE_GENERIC) == 0 || Build.MODEL.compareTo("sdk") == 0 || Build.PRODUCT.compareTo("sdk") == 0 || Build.HARDWARE.compareTo("goldfish") == 0;
    }

    public static boolean oZ7qYn(Context context) {
        return false;
    }

    public static boolean osx7Pl0E() {
        for (String str : zDWsfFRp) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean q1ORKN() {
        File[] fileArr = {new File("/proc/tty/drivers"), new File("/proc/cpuinfo")};
        for (int i10 = 0; i10 < 2; i10++) {
            File file = fileArr[i10];
            if (file.exists() && file.canRead()) {
                byte[] bArr = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                } catch (Exception e10) {
                    e10.getMessage();
                }
                String str = new String(bArr);
                for (String str2 : ivfTYNl) {
                    if (str.indexOf(str2) != -1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean qLLw0g() {
        for (String str : aXYSYCVY) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean rjljd6i(Context context) {
        try {
            String line1Number = ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getLine1Number();
            for (String str : eszJ2B0a) {
                if (str.equalsIgnoreCase(line1Number)) {
                    return true;
                }
            }
        } catch (SecurityException e10) {
            e10.toString();
        }
        return false;
    }

    public static String[] uTIfLNK0(String str) {
        return (String[]) new Gson().fromJson(str, String[].class);
    }

    public static boolean zDWsfFRp() {
        for (String str : oZ7qYn) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean zPJpxWz() {
        for (String str : rjljd6i) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }
}
