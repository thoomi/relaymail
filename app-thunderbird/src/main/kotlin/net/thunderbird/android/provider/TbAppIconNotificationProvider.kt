package net.thunderbird.android.provider

import net.thunderbird.android.R
import net.thunderbird.core.android.common.provider.NotificationIconResourceProvider

class TbAppIconNotificationProvider : NotificationIconResourceProvider {
    override val pushNotificationIcon: Int
        get() = R.mipmap.ic_launcher_monochrome
}
