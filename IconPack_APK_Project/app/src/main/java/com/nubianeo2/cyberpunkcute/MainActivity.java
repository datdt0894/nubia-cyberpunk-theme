package com.nubianeo2.cyberpunkcute;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnLockWall).setOnClickListener(v ->
                setWallpaper(R.drawable.wall_lock, WallpaperManager.FLAG_LOCK, "Đã đặt hình nền Màn hình khóa!"));

        findViewById(R.id.btnHomeWall).setOnClickListener(v ->
                setWallpaper(R.drawable.wall_home, WallpaperManager.FLAG_SYSTEM, "Đã đặt hình nền Màn hình chính!"));

        findViewById(R.id.btnApplyLawnchair).setOnClickListener(v -> applyLauncher("lawnchair"));
        findViewById(R.id.btnApplyNova).setOnClickListener(v -> applyLauncher("nova"));
    }

    private void setWallpaper(int resId, int flag, String okMsg) {
        new Thread(() -> {
            try {
                WallpaperManager wm = WallpaperManager.getInstance(this);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    wm.setResource(resId, flag);
                } else {
                    wm.setResource(resId);
                }
                runOnUiThread(() -> Toast.makeText(this, okMsg, Toast.LENGTH_SHORT).show());
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Không đặt được: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    private void applyLauncher(String target) {
        try {
            Intent intent;
            if ("nova".equals(target)) {
                intent = new Intent("com.teslacoilsw.launcher.APPLY_ICON_THEME");
                intent.setPackage("com.teslacoilsw.launcher");
                intent.putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_TYPE", "GO");
                intent.putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_PACKAGE", getPackageName());
            } else {
                intent = new Intent("app.lawnchair.APPLY_ICONS");
                intent.putExtra("packageName", getPackageName());
            }
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this,
                    "Hãy mở Cài đặt Launcher -> Biểu tượng -> chọn 'Cyberpunk Cute Theme'!",
                    Toast.LENGTH_LONG).show();
        }
    }
}
