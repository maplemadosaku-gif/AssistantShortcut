package jp.assistshortcut;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

/** 設定の「デジタルアシスタントアプリ」画面を開くだけのアプリ */
public class MainActivity extends Activity {

    // 上から順に試す（端末によって開ける画面が違うため）
    private static final String[] ACTIONS = {
            Settings.ACTION_VOICE_INPUT_SETTINGS,        // デジタルアシスタントアプリ（アシストと音声入力）
            Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS, // デフォルトのアプリ
            Settings.ACTION_SETTINGS                      // 設定トップ
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        boolean opened = false;
        for (String action : ACTIONS) {
            try {
                startActivity(new Intent(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                opened = true;
                break;
            } catch (ActivityNotFoundException | SecurityException e) {
                // 次の候補へ
            }
        }
        if (!opened) {
            Toast.makeText(this, R.string.open_failed, Toast.LENGTH_LONG).show();
        }
        finish();
    }
}
