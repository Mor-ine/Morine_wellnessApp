package com.example.morine_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    private var myInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here

//        initialize mobile ads
        MobileAds.initialize(applicationContext)

//        call function to load  interstitial ad
        loadInterstitialAd()

//        variable for the view to show ad

        val adView: AdView = findViewById(R.id.adview)

//      variable to start ad recieved from admob servers
        val adRequest = AdRequest.Builder().build()

//        show the add in the ui
        adView.loadAd(adRequest)

        val healthy_recipe_btn : Button = findViewById(R.id.healthy_recipes)
        val nutrition_advice_btn: Button = findViewById(R.id.nutrition_advice)

        healthy_recipe_btn.setOnClickListener {
            val intent = Intent (applicationContext, HealthyRecipesActivity::class.java)

            startActivity(intent)
//            show interstitial ad
            showInterstitialAd()
        }
//        end of healthy_recipe_btn

        nutrition_advice_btn.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)
        }
//        end of nutrition _advice_btn

        val contact_us_btn : Button = findViewById(R.id.contact_us)
        contact_us_btn.setOnClickListener {
            val intent = Intent (applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
//        end  of contact_us_btn
        val meditationBtn : Button = findViewById(R.id.meditation)
        meditationBtn.setOnClickListener {
            val intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)
        }
//        end of meditation
        val hydrartionalertBtn : Button = findViewById(R.id.hydrationalert)
        meditationBtn.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)

        }
// end of hydrationalert

        }

//    function to load interstitial ad
fun loadInterstitialAd(){
//    request ad from admob servers

    val adRequest = AdRequest.Builder().build()

    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback () {
            override fun onAdLoaded(ad: InterstitialAd) {
                myInterstitialAd =ad

            }

            override fun onAdFailedToLoad(error: LoadAdError) {
                myInterstitialAd = null

            }
        }
    )
 }

//    function to show the ad
fun showInterstitialAd () {
    if (myInterstitialAd != null) {
        myInterstitialAd?.show(this)
    }else {
        Toast.makeText(this,"Ad not loaded", Toast.LENGTH_SHORT).show()
    }
}

}
