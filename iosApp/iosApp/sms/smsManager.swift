//
//  smsManager.swift
//  iosApp
//
//  Created by Shouvick Bachhar on 13/11/25.
//

import Foundation
import UIKit

@objc public class SmsHandler: NSObject {
    @objc public static func sendSMS(to number: String, withMessage message: String) {
        // Create SMS URL string
        let smsURL = "sms:\(number)&body=\(message)"
        
        // Encode the URL to handle spaces and special characters
        if let encodedURL = smsURL.addingPercentEncoding(withAllowedCharacters: .urlQueryAllowed),
           let url = URL(string: encodedURL) {
            
            // Open the URL
            if UIApplication.shared.canOpenURL(url) {
                UIApplication.shared.open(url, options: [:], completionHandler: nil)
            } else {
                print("Device cannot send SMS")
            }
        } else {
            print("Failed to encode SMS URL")
        }
    }
}
