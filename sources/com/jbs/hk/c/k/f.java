package com.jbs.hk.c.k;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static void a(File file, File file2) throws Throwable {
        FileChannel fileChannel;
        if (!file2.getParentFile().exists()) {
            file2.getParentFile().mkdirs();
        }
        if (!file2.exists()) {
            file2.createNewFile();
        }
        FileChannel channel = null;
        try {
            FileChannel channel2 = new FileInputStream(file).getChannel();
            try {
                channel = new FileOutputStream(file2).getChannel();
                channel.transferFrom(channel2, 0L, channel2.size());
                if (channel2 != null) {
                    channel2.close();
                    if (channel != null) {
                        channel.close();
                    }
                }
                if (channel != null) {
                    channel.close();
                    if (channel2 != null) {
                        channel2.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                FileChannel fileChannel2 = channel;
                channel = channel2;
                fileChannel = fileChannel2;
                if (channel != null) {
                    channel.close();
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                }
                if (fileChannel != null) {
                    fileChannel.close();
                    if (channel != null) {
                        channel.close();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileChannel = null;
        }
    }

    public static void b(String str, String str2, String str3) throws Throwable {
        try {
            File file = new File(str);
            File file2 = new File(str2, file.getName());
            if (!file2.exists()) {
                a(file, file2);
            }
            if (file.isDirectory()) {
                for (String str4 : file.list()) {
                    b(new File(file, str4).getPath(), file2.getPath(), str3);
                }
                return;
            }
            a(file, file2);
            File file3 = new File(str2, str3 + ".db");
            file2.setWritable(true);
            file2.renameTo(file3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void c(String str) throws Throwable {
        Log.d("EXPORTLOCAL", com.jbs.hk.c.helper.c.f11015c + str.trim() + ".db " + com.jbs.hk.c.helper.c.f11014b + " " + com.jbs.hk.c.helper.c.f11018f);
        StringBuilder sb = new StringBuilder();
        sb.append(com.jbs.hk.c.helper.c.f11015c);
        sb.append(str.trim());
        sb.append(".db");
        b(sb.toString(), com.jbs.hk.c.helper.c.f11014b, com.jbs.hk.c.helper.c.f11018f);
    }

    public static void d(Context context, String str) throws Throwable {
        if (Build.VERSION.SDK_INT >= 30) {
            b(com.jbs.hk.c.helper.c.f11013a, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath() + "/HysabKytab/Backup", str);
            return;
        }
        b(com.jbs.hk.c.helper.c.f11013a, Environment.getExternalStorageDirectory().getAbsolutePath() + "/HysabKytab", str);
    }
}
