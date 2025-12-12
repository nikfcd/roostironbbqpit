package com.roostironbbqpit.arroobbq.activities

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.roostironbbqpit.arroobbq.R

class CountryCodeAdapter(
    context: Context,
    private val countryCodes: List<CountryCode>
) : ArrayAdapter<CountryCode>(context, R.layout.item_country_code, countryCodes) {
    
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_country_code, parent, false)
        
        val countryCode = countryCodes[position]
        val textView = view.findViewById<TextView>(R.id.countryCodeText)
        textView.text = "${countryCode.flag} ${countryCode.code}"
        
        return view
    }
    
    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_country_code_dropdown, parent, false)
        
        val countryCode = countryCodes[position]
        val textView = view.findViewById<TextView>(R.id.countryCodeText)
        textView.text = "${countryCode.flag} ${countryCode.code}  ${countryCode.name}"
        
        return view
    }
}

