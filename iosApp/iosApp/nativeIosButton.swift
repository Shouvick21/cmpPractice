//
//  nativeIosButton.swift
//  iosApp
//
//  Created by Shouvick Bachhar on 02/01/26.
//

import SwiftUI
import ComposeApp

class IosNativeViewFactory  : NativeViewFactory{

    
    static var shared = IosNativeViewFactory()
    

    func createBottomSheetHost(isOpen: Bool) -> UIViewController {
        let view = SheetWrapperNative(showSheet: isOpen)
        return UIHostingController(rootView: view)
    }
    
    
    func createButtonView(label: String, onClick: @escaping () -> Void) -> UIViewController {
        let view = nativeIosButton(label: label, action: onClick)
        return UIHostingController(rootView: view)
    }

    
}
struct nativeIosButton: View {
    var label : String
    var action : () -> Void
    var body: some View {
        Button(action: action){
            Text(label).font(.headline)
        }
    }
}

struct SheetWrapperNative: View {

    @State private var showSheet: Bool

    init(showSheet: Bool) {
        _showSheet = State(initialValue: showSheet)
    }

    var body: some View {
        ZStack{
            Color.red
                .sheet(isPresented: $showSheet) {
                    sheetContentView()
                }
        }
        
    }
}











#Preview {
    nativeIosButton(label: "Ios Button", action: {})
}
