package com.example.dialogboxandalertdialog

import android.content.DialogInterface
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.dialogboxandalertdialog.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btn1.setOnClickListener {
            val builder1 = AlertDialog.Builder(this)
            builder1.setTitle("Are you sure?")
            builder1.setMessage("Do you want to close the App")
            builder1.setIcon(R.drawable.baseline_exit_to_app_24)
            builder1.setPositiveButton("Yes",DialogInterface.OnClickListener { dialogInterface, _ ->
                //user click positive button ? What Action should be perform.
                finish()
            })
            builder1.setNegativeButton("No", DialogInterface.OnClickListener { dialogInterface, _ ->
                //What Action should be perform when is not Clicked?
            })
            builder1.show()
        }


        binding.btn2.setOnClickListener {
            val builder2 = AlertDialog.Builder(this)
            builder2.setTitle("Are you sure?")
            builder2.setMessage("Do you want to close the App")
            builder2.setIcon(R.drawable.baseline_exit_to_app_24)
            builder2.setPositiveButton("Yes",DialogInterface.OnClickListener { dialogInterface, _ ->
                //user click positive button ? What Action should be perform.
                finish()
            })
            builder2.setNegativeButton("No", DialogInterface.OnClickListener { dialogInterface, _ ->
                //What Action should be perform when is not Clicked?
            })
            builder2.show()
        }



    }
}