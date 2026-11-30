package com.android.settings.deviceinfo.firmwareversion

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.android.settings.R
import com.android.settingslib.metadata.PreferenceMetadata
import com.android.settingslib.metadata.PreferenceSummaryProvider

class DeviceMaintainerPreference :
    PreferenceMetadata, PreferenceSummaryProvider {

    override val key: String
        get() = "device_maintainer"

    override val purpose: Int
        get() = R.string.os_firmware_version_purpose

    override val title: Int
        get() = R.string.device_maintainer_title

    override val indexable
        get() = false

    override fun getSummary(context: Context): CharSequence =
        context.getString(R.string.build_maintainer_summary)

    override fun intent(context: Context): Intent =
        Intent(Intent.ACTION_VIEW,
            Uri.parse("https://github.com/dewil-dev"))
}
