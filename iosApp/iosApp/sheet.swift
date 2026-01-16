//
//  sheet.swift
//  iosPractice
//
//  Created by Shouvick Bachhar on 02/01/26.
//

import SwiftUI

struct sheet: View {
    
    @State var showSheet : Bool = false
    
    var body: some View {
        
       ZStack{
           // Color.red.edgesIgnoringSafeArea(.all)

            Button(
        
                action:{
                    showSheet.toggle()
                }
                , label: {
                    Text("Button")
                        .foregroundColor(Color.red)
                        .padding(20)
                    
                        .background(Color.white.cornerRadius(10))
                }
            )
            .frame(width: 200, height: 50)
        Text("asdfghjkjhgfdewedrfgthjkjhds")
            sheetwrapper(showSheet: $showSheet)
            
            
            
       }
    }
}

struct sheetwrapper : View {
    
    @Binding var showSheet : Bool
    
    var body: some View {
        Color.clear
            .sheet(isPresented: $showSheet,
                   content: {
                sheetContentView()
            })
    }
}


struct sheetContentView : View {
    @Environment(\.presentationMode) var presentationMode
    var body: some View {
        ZStack(alignment: Alignment.topLeading){
            Color.yellow.edgesIgnoringSafeArea(.all)
            
            Button(
                action:{
                    presentationMode.wrappedValue.dismiss()
                }
                , label: {
                    Text("Button")
                        .foregroundColor(Color.red)
                        .padding(20)
                        .background(Color.white.cornerRadius(10))
                }
            )
            
            
            
        }
    }
}

#Preview {
    sheet()
    //sheetContentView()
}
