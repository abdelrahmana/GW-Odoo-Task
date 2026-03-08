//
//  AppDelegate.swift
//  iosApp
//
//  Created by abdelrahman salah on 10/07/2025.
//  Copyright © 2025 orgName. All rights reserved.
//


import UIKit
import ComposeApp // <-- this is your shared module, adjust if needed

@UIApplicationMain
class AppDelegate: UIResponder, UIApplicationDelegate {

    var window: UIWindow?

    // Reference to shared ViewController
    static let rootViewController = MainViewControllerKt.MainViewController(
        backgroundViewFactory: VideoBackgroundFactory.shared // adjust based on your factory
    )

    func application(_ application: UIApplication, didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey : Any]? = nil) -> Bool {
        return true
    }
}
