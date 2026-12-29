/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.setupwizard.settings

import android.content.Intent
import org.lineageos.setupwizard.base.SubBaseActivity
import org.lineageos.setupwizard.util.SetupWizardUtils

class ExtraButtonsActivity : SubBaseActivity() {

    override fun onStartSubactivity() {
        val extraButtons =
            resources.getIntArray(
                org.lineageos.platform.internal.R.array.config_extraButtonScanCodes
            )
        if (extraButtons.isEmpty()) {
            SetupWizardUtils.disableComponent(this, ExtraButtonsActivity::class.java)
            finishAction(RESULT_OK)
            return
        }
        startSubactivity(Intent(ACTION_EXTRA_BUTTON_SETUP))
    }

    companion object {
        private const val ACTION_EXTRA_BUTTON_SETUP =
            "org.lineageos.lineageparts.EXTRA_BUTTON_SETUP"
    }
}
